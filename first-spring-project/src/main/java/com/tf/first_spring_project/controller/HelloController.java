package com.tf.first_spring_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @GetMapping("/")
    @ResponseBody
    public String hello() {
        return """
                <!DOCTYPE HTML>
                <html>
                <head>
                    <title>Welcome</title>
                    <meta charset="UTF-8"/>
                    <style>
                        body {
                            margin: 0;
                            height: 100vh;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            background-color: #e8f1f5;
                            font-family: Arial, sans-serif;
                            color: #1f3a52;
                        }
                        h1 {
                            font-size: 3rem;
                        }
                    </style>
                </head>
                <body>
                    <h1>Hello, World!</h1>
                </body>
                </html>
                """;
    }

    @GetMapping("/greeting")
    public String greeting(@RequestParam(name="name", required=false, defaultValue="World") String name, Model model) {
        model.addAttribute("name", name);
        return "greeting";
    }
}