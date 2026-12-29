package com.assetweb.assetweb.Repository;
import com.assetweb.assetweb.Entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member,Long> {
    boolean existsByAccount(String account);
    boolean existsByEmail(String email);
    Optional<Member> findByAccount(String account);
}
