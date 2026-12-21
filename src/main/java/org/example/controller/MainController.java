package org.example.controller;

import org.example.model.AreaChecker;
import org.example.model.CheckResult;
import org.example.model.ResultsBean;
import org.example.model.Validator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class MainController {
    private final ResultsBean results;

    public MainController(ResultsBean results) {
        this.results = results;
    }

    @GetMapping("/")
    public String stats(Model model) {
        model.addAttribute("stats", results);
        return "stats";
    }

    @GetMapping("/main")
    public String main(Model model) {
        model.addAttribute("results", results.getResults());
        return "main";
    }

    @PostMapping("/check")
    public String check(@RequestParam(name = "x", required = false) String x,
                        @RequestParam(name = "y", required = false) String y,
                        @RequestParam(name = "r", required = false) String[] r,
                        RedirectAttributes redirect) {
        long start = System.nanoTime();
        try {
            Validator.Validated data = Validator.validate(x, y, r);
            boolean hit = AreaChecker.isHit(data.x(), data.y(), data.r());
            long execNanos = System.nanoTime() - start;

            CheckResult result = new CheckResult(data.x(), data.y(), data.r(), hit,
                    ResultsBean.now(), execNanos);
            results.add(result);
            redirect.addFlashAttribute("last", result);
        } catch (Validator.ValidationException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }
        // 302 Found
        return "redirect:/main";
    }

    @PostMapping("/clear")
    public String clear() {
        results.clear();
        return "redirect:/";
    }
}