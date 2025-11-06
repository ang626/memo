package com.example.memo.Memo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/Jung")
public class JungController {
    private List<Map<String, Object>> Jungs = new ArrayList<>();

    @PostMapping("/add")
    public String addJung(@RequestBody Map<String, Object> Jung) {
        return "";
    }
}
