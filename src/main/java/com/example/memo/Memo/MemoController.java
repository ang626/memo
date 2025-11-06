package com.example.memo.Memo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
public class MemoController {
    // create
    @Autowired
    private MemoRepository memoRepository;

    @GetMapping("/memoList")
    public String index(Model model) {
        List<Memo> allList = memoRepository.findAll();

        model.addAttribute("allList", allList);

        return "index";
    }

    @GetMapping("/new")
    public String newMemo(){
      return "new";
    }

    @PostMapping("/new/confirm")
    public String confirm(MemoForm form){
        log.info(form.toString());
        Memo memoEntity = form.toEntity();


        memoRepository.save(memoEntity);


        return "redirect:/memoList";
    }
    // 수정
    @GetMapping("/memoList/{id}")
    public String memoList(@PathVariable Long id, Model model){
        Memo memo = memoRepository.findById(id).orElse(null);
        if (memo == null) {
            return "err";
        }
        model.addAttribute("listA", memo);
        return "c";
    }



    @GetMapping("/memoList/{id}/edit")
    public String editMemo(@PathVariable Long id, Model model){
        Memo memo = memoRepository.findById(id).orElse(null);
        if (memo == null) {
            return "err";
        }
        model.addAttribute("memo", memo);
        return "u";
    }

    @PostMapping("/memoList/{id}/update")
    public String update(@PathVariable Long id, MemoForm form){
        Memo memoEntity = form.toEntity();

        Memo target = memoRepository.findById(id).orElse(null);
        if (target == null) {
            return "err";
        }
        target.setTitle(memoEntity.getTitle());
        target.setContent(memoEntity.getContent());
        memoRepository.save(target);

        return "redirect:/memoList/" + id;
    }

    // DELETE
    @PostMapping("/memoList/{id}/delete")
    public String delete(@PathVariable Long id){
        Memo target = memoRepository.findById(id).orElse(null);
        if (target==null) {
            return "err";
        }
        memoRepository.delete(target);
        return "redirect:/memoList";
    }





}
