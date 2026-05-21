package re.bt2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // Giả lập role hiện tại
    private final String currentUserRole = "VIP";

    @Before("execution(* re.bt2.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {

        // Kiểm tra quyền
        if (!currentUserRole.equals("ADMIN")) {

            // Ném exception để chặn method gốc
            throw new RuntimeException(
                    "TRUY CẬP BỊ TỪ CHỐI! User không có quyền ADMIN"
            );
        }

        System.out.println(
                "ACCESS GRANTED -> " +
                        joinPoint.getSignature().getName()
        );
    }
}
