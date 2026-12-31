package com.assetweb.assetweb.Service;
import com.assetweb.assetweb.DTO.LoginRequest;
import com.assetweb.assetweb.Entity.Member;
import com.assetweb.assetweb.DTO.RegisterRequest;
import com.assetweb.assetweb.Repository.MemberRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.assetweb.assetweb.DTO.LoginRequest;
@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public MemberService(MemberRepository memberRepository){this.memberRepository=memberRepository;}
    @Transactional
    public Member register(RegisterRequest request){
        if(!request.getPassword().equals(request.getConfirmPassword())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"兩次密碼輸入不一致");
        }
        String account = request.getAccount().trim();
        if(memberRepository.existsByAccount(account)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"此帳號已經有人使用過");
        }
        if(memberRepository.existsByEmail(request.getEmail())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"此信箱已經有註冊過");
        }
        Member member=new Member();
        member.setAccount(account);
        member.setPassword(passwordEncoder.encode(request.getPassword()));
        member.setName(request.getName().trim());
        member.setAddress(request.getAddress());
        member.setPhone(request.getPhone());
        member.setEmail(request.getEmail());

        return memberRepository.save(member);



    }
    public Member login(LoginRequest request){
        String account= request.getAccount().trim();
        Member member = memberRepository.findByAccount(account).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"帳號或密碼錯誤"));
        if(!passwordEncoder.matches(request.getPassword(),member.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"帳號或密碼錯誤");
        }
return member;
    }

}
