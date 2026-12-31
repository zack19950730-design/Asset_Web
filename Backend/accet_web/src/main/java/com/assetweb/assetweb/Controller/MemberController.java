package com.assetweb.assetweb.Controller;
import com.assetweb.assetweb.DTO.LoginRequest;
import com.assetweb.assetweb.Entity.Member;
import com.assetweb.assetweb.DTO.RegisterRequest;

import com.assetweb.assetweb.Service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.aspectj.bridge.IMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;


import java.util.Map;

@CrossOrigin(origins="http://127.0.0.1:5501",allowCredentials = "true")
@RestController
@RequestMapping("/api/member")
public class MemberController {
    private final MemberService memberService;
    public MemberController(MemberService memberService){
        this.memberService=memberService;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String,Object>>register(@Valid@RequestBody RegisterRequest request){
        Member member=memberService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message","註冊成功",
                "account",member.getAccount()
        ));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>>handleValidation(MethodArgumentNotValidException e){
        String message=e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        return ResponseEntity.badRequest().body(Map.of("message",message));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>> login (@Valid@RequestBody LoginRequest request, HttpServletRequest httpRequest){
        Member member=memberService.login(request);
        httpRequest.getSession();
        httpRequest.changeSessionId();
        httpRequest.getSession().setAttribute("memberId",member.getId());
        return ResponseEntity.ok(Map.of(
                "message","你好，登入成功",
                "account",member.getAccount(),
                "name",member.getName()

        ));
    }
    @GetMapping("/me")
    public ResponseEntity<Map<String,Object>>me (@SessionAttribute(name = "memberId",required = false)Long memberId){
        if (memberId==null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message","請先登入"));
        }
        return ResponseEntity.ok(Map.of(
                "memberId",memberId
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String,Object>>logout(HttpSession session){
        session.invalidate();
        return ResponseEntity.ok(Map.of(
                "message","登出帳號"));
    }
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String,String>>handleStatus(ResponseStatusException e){
        return ResponseEntity.status(e.getStatusCode()).body(Map.of(
                "message",e.getReason()));
    }




}
