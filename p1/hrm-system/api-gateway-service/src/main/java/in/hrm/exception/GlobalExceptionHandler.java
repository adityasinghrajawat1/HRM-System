//package in.hrm.exception;
//
//import in.hrm.constants.Message;
//import in.hrm.response.ApiResponse;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler
//{
//    @ExceptionHandler(NotFoundException.class)
//    public ResponseEntity<ApiResponse<Object>> handleNotFoundException(NotFoundException e)
//    {
//        ApiResponse<Object> response = ApiResponse.builder()
//                .statusCode(HttpStatus.NOT_FOUND.value())
//                .message(e.getMessage())
//                .data(Message.FAIL)
//                .build();
//        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ApiResponse<Object>> handleException(Exception e)
//    {
//        ApiResponse<Object> response = ApiResponse.builder()
//                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
//                .data(Message.FAIL)
//                .message(e.getMessage())
//                .build();
//        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
//    }
//}
