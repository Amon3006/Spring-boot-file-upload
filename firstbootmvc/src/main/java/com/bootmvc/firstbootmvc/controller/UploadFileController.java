package com.bootmvc.firstbootmvc.controller;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.tomcat.util.http.fileupload.FileUpload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

import com.bootmvc.firstbootmvc.entity.FileModel;

@Controller
public class UploadFileController {

	@Autowired
	StandardServletMultipartResolver resolver;
	
	@RequestMapping("/uploadFile")
	public void prepareUploadfile(Model data) {
		data.addAttribute("objFile", new FileUpload());
	}
	
	@RequestMapping(path = "/fileUploaded", method = RequestMethod.POST)
	public String uploadFile(@ModelAttribute("objFile") FileModel objFile) {
		try(FileOutputStream fos = new FileOutputStream("C:\\Users\\pgcp-ac\\Pictures\\TEST\\"+objFile.getFileAttachment().getOriginalFilename())) {
			fos.write(objFile.getFileAttachment().getBytes());
			return "fileUploadedSuccess";
		}catch(IOException e) {
			e.printStackTrace();
		}
		return "fileUploadFailed";
		
	}
	
}
