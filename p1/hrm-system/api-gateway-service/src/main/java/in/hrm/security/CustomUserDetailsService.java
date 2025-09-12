//package in.hrm.security;
//
//import in.hrm.client.UserClient;
//import in.hrm.dtos.UserResponse;
//import in.hrm.exception.NotFoundException;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.stereotype.Service;
//
//import java.util.stream.Collectors;
//
////Implements User DetailsService to load user-specific data from the database.
//@Service
//public class CustomUserDetailsService implements UserDetailsService
//{
//
//    private final UserClient userClient;
//
//    public CustomUserDetailsService(UserClient userClient) {
//        this.userClient = userClient;
//    }
//
//    @Override
//    public UserDetails loadUserByUsername(String email) throws NotFoundException {
//        UserResponse user = userClient.getUserByEmail(email);
//
//        if (user == null) {
//            throw new NotFoundException("User not found with email: " + email);
//        }
//
//        return new User(
//                user.getEmail(),
//                user.getPassword(),
//                user.getRoles().stream()
//                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
//                        .collect(Collectors.toList())
//        );
//    }
//}
