//package in.hrm.security;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//public class JwtFilter extends OncePerRequestFilter
//{
//    @Autowired
//    private Helper helper;
//
//    @Autowired
//    private CustomUserDetailsService userDetailsService;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
//    {
//        String authHeader = request.getHeader("Authorization");
//        System.out.println(authHeader);
//        String jwtToken = null;
//        String username = null;
//
//        if(authHeader != null && authHeader.startsWith("Bearer "))
//        {
//            jwtToken = authHeader.substring(7);
//
//            try {
//                username = helper.extractUsername(jwtToken);
//            }
//            catch (IllegalArgumentException e)
//            {
//                System.out.println("Unable to get JWT Token");
//            }
//            catch (Exception e)
//            {
//                System.out.println("JWT Token has expired or is invalid");
//            }
//        }
//        else
//        {
//            System.out.println("JWT Token does not exists or does not begin with Bearer String");
//        }
//
//        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null)
//        {
//            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
//
//            System.out.println("Roles from token : "+userDetails.getAuthorities());
//            if (helper.validateToken(jwtToken,userDetails))
//            {
//                UsernamePasswordAuthenticationToken authToken =
//                        new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());
//
//                SecurityContextHolder.getContext().setAuthentication(authToken);
//                request.setAttribute("username", userDetails.getUsername());
//            }
//        }
//        filterChain.doFilter(request,response);
//    }
//}
