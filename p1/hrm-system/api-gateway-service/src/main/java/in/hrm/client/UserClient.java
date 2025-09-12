//package in.hrm.client;
//
//
//import in.hrm.dtos.UserResponse;
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//
//@FeignClient(name = "common-service", url = "http://localhost:8083")
//public interface UserClient
//{
//    @GetMapping("/users/{email}")
//    UserResponse getUserByEmail(@PathVariable("email") String email);
//}
