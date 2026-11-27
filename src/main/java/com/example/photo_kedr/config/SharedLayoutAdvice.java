package com.example.photo_kedr.config;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice(annotations = Controller.class)
public class SharedLayoutAdvice {
	@ModelAttribute
	public void addCurrentUser(Model model) {
		Authentication authentication = SecurityContextHolder
			.getContext()
			.getAuthentication();
		if (authentication != null && authentication.isAuthenticated()
			&& !(authentication instanceof AnonymousAuthenticationToken)) {
			model.addAttribute(
				"currentUser",
				authentication.getName()
			);
		}
	}
}
