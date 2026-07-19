package com.book.helper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileUploadHelper {
	
	
//	public final String UPLOAD_DIR="//home//jayesh//Spring Boot//bootrestbook//src//main//resources//static//images";
	public final String UPLOAD_DIR = new ClassPathResource("static/image").getFile().getAbsolutePath();
	
	public FileUploadHelper() throws IOException {
		
	}
	
	public boolean uploadFile(MultipartFile multipartFile) {
		
		boolean flag = false;
		
		try {
			
//			InputStream is = multipartFile.getInputStream();
//			byte data[] = new byte[is.available()];
//			is.read();
//			
//			
////		write 
//			FileOutputStream fos = new FileOutputStream(UPLOAD_DIR+"//"+multipartFile.getOriginalFilename());
//			fos.write(data);
//			
//			fos.flush();
//			fos.close();
			
			
			// Below line is the replacement for above code
			Files.copy(multipartFile.getInputStream(), Paths.get(UPLOAD_DIR+"//"+multipartFile.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);
			
			flag = true;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return flag;
	}
}
