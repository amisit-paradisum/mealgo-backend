package org.example.ssakssakmeal.userIO.auth.oauth2

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

class JwtAuthFilter(private val jwtProvider: JwtUtil) : OncePerRequestFilter() {

    override fun doFilterInternal(request: HttpServletRequest, response: HttpServletResponse, chain: FilterChain) {
        val token = extractJwtFromHeader(request)
        if (token != null) {
            val authentication = getAuthentication(token)
            SecurityContextHolder.getContext().authentication = authentication
        }

        chain.doFilter(request, response)
    }

    private fun chooseToken(a:String?,b:String?):String?{
        if(a!=null && jwtProvider.validateToken(a)) {
            return a;
        }
        if(b!=null && jwtProvider.validateToken(b)) {
            return b;
        }
        return null;
    }
    private fun extractJwtFromHeader(request: HttpServletRequest): String? {
        val bearer = request.getHeader("Authorization")
            ?.takeIf { it.startsWith("Bearer ") }
            ?.substring(7);
        val cookieToken = request.cookies
            ?.firstOrNull{ it.name == "refreshToken" }
            ?.value
        return chooseToken(cookieToken, bearer)
    }

    private fun getAuthentication(token: String): Authentication {
        println("logggerrererer3")
        val userId = jwtProvider.getUserIdFromToken(token)
        return UsernamePasswordAuthenticationToken(userId, null, emptyList())
    }
}