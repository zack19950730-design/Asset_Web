package com.assetweb.assetweb.Controller;
import com.assetweb.assetweb.Entity.Member;
import com.assetweb.assetweb.DTO.RegisterRequest;

import com.assetweb.assetweb.Service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;


import java.util.Map;

@CrossOrigin(origins={"http://127.0.0.1:5501","http://127.0.0.1:5501"})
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




}
