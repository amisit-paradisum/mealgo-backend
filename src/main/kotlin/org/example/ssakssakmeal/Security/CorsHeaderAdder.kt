package org.example.ssakssakmeal.Security


import org.springframework.core.Ordered
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import java.io.IOException
import jakarta.servlet.*
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse

// Spring Security 필터보다 먼저 실행되도록 가장 높은 우선순위로 설정합니다.
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
class CorsHeaderAdder : Filter {

    @Throws(IOException::class, ServletException::class)
    override fun doFilter(req: ServletRequest, res: ServletResponse, chain: FilterChain) {
        val response = res as HttpServletResponse
        val request = req as HttpServletRequest

        // 1. 모든 오리진 허용 (로컬호스트를 포함하여 모든 요청을 통과시킵니다)
        response.setHeader("Access-Control-Allow-Origin", "*")

        // 2. 허용할 메소드 설정 (Preflight 요청 처리를 위해 OPTIONS 포함)
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, PUT, OPTIONS, DELETE, PATCH")

        // 3. 허용할 헤더 설정
        response.setHeader("Access-Control-Allow-Headers", "Authorization, Content-Type, Accept, X-Requested-With")

        // 4. Preflight 요청 캐시 시간 (선택 사항, 성능 개선)
        response.setHeader("Access-Control-Max-Age", "3600")

        // 5. 인증 정보 허용 (AllowCredentials는 "*" 사용 시 false여야 하므로, 헤더를 추가하지 않습니다)
        // 만약 특정 오리진만 허용한다면 response.setHeader("Access-Control-Allow-Credentials", "true")를 추가합니다.

        // OPTIONS 요청(Preflight)이라면 응답 헤더만 설정하고 바로 응답을 돌려줍니다.
        if ("OPTIONS".equals(request.method, ignoreCase = true)) {
            response.status = HttpServletResponse.SC_OK
        } else {
            // 실제 요청이라면 필터 체인을 계속 진행합니다.
            chain.doFilter(req, res)
        }
    }

    override fun init(filterConfig: FilterConfig) {}
    override fun destroy() {}
}
