package com.library.main;

import com.library.view.LoginView;
import com.library.controller.AuthController;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // We removed the "UIManager" code. 
        // Now it uses your computer's default, smooth look.
        
        SwingUtilities.invokeLater(() -> {
            LoginView view = new LoginView();
            new AuthController(view);
            view.setVisible(true);
        });
    }
}