package com.MAMA.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

@RestController
@RequestMapping("/imageupload")
public class ImagesFileAddingController {

	private static final String UPLOAD_DIR = "C:\\Users\\Administrator\\Desktop\\Images\\mama's Images"; // Change this
																											// path as
																											// needed

	@PostMapping("/image")
	public String uploadImage(@RequestParam("file") MultipartFile file) {
		try {
			// Create the directory if it doesn't exist
			File uploadDir = new File(UPLOAD_DIR);
			if (!uploadDir.exists()) {
				uploadDir.mkdirs();
			}

			// Save the file
			String filePath = Paths.get(UPLOAD_DIR, file.getOriginalFilename()).toString();
			file.transferTo(new File(filePath));

			return "File uploaded successfully: " + filePath;
		} catch (IOException e) {
			return "File upload failed: " + e.getMessage();
		}
	}

}
