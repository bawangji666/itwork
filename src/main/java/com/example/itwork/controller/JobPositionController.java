package com.example.itwork.controller;

import com.example.itwork.model.JobPosition;
import com.example.itwork.service.JobPositionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class JobPositionController {

    private final JobPositionService service;

    public JobPositionController(JobPositionService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/positions";
    }

    @GetMapping("/positions")
    public String list(@RequestParam(required = false) String company,
                       @RequestParam(required = false) String job,
                       @RequestParam(required = false) String location,
                       @RequestParam(required = false) String keyword,
                       Model model) {
        List<JobPosition> positions = service.list(company, job, location, keyword);
        model.addAttribute("positions", positions);
        model.addAttribute("company", company);
        model.addAttribute("job", job);
        model.addAttribute("location", location);
        model.addAttribute("keyword", keyword);
        return "positions/list";
    }

    @GetMapping("/positions/new")
    public String addForm(Model model) {
        model.addAttribute("jobPosition", new JobPosition());
        model.addAttribute("actionUrl", "/positions");
        model.addAttribute("title", "添加岗位");
        return "positions/form";
    }

    @PostMapping("/positions")
    public String create(@ModelAttribute JobPosition jobPosition) {
        service.save(jobPosition);
        return "redirect:/positions";
    }

    @GetMapping("/positions/{id}/edit")
    public String editForm(@PathVariable Integer id, Model model) {
        JobPosition jobPosition = service.findById(id).orElseThrow(() -> new IllegalArgumentException("岗位不存在: " + id));
        model.addAttribute("jobPosition", jobPosition);
        model.addAttribute("actionUrl", "/positions/" + id);
        model.addAttribute("title", "修改岗位");
        return "positions/form";
    }

    @GetMapping("/positions/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        JobPosition jobPosition = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("岗位不存在: " + id));
        model.addAttribute("jobPosition", jobPosition);
        return "positions/detail";
    }

    @PostMapping("/positions/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute JobPosition jobPosition) {
        jobPosition.setId(id);
        service.save(jobPosition);
        return "redirect:/positions";
    }

    @PostMapping("/positions/{id}/delete")
    public String delete(@PathVariable Integer id) {
        service.deleteById(id);
        return "redirect:/positions";
    }
}