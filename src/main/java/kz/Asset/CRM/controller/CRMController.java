package kz.Asset.CRM.controller;

import kz.Asset.CRM.db.DBManager;
import kz.Asset.CRM.modal.ApplicationRequest;
import kz.Asset.CRM.modal.Course;
import kz.Asset.CRM.repository.CRMRepository;
import kz.Asset.CRM.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/crm")
public class CRMController {
    private final CRMRepository crmRepository;
    private final CourseRepository courseRepository;

    @GetMapping("home")
    public String home(Model model) {
        List<ApplicationRequest> applicationRequests = crmRepository.findAll();//DBManager.getApplicationRequests();
        model.addAttribute("applicationRequests", applicationRequests);
        return "home";
    }

    @GetMapping("newApplications")
    public String newApplications(Model model) {
        List<ApplicationRequest> newApplications = crmRepository.findAllByHandled(false);//crmRepository.getNewApplicationRequests();//DBManager.getNewApplicationRequests();
        model.addAttribute("newApplications", newApplications);
        return "newApplications";
    }

    @GetMapping("processedApplications")
    public String processedApplications(Model model) {
        List<ApplicationRequest> processedApplications = crmRepository.findAllByHandled(true);//crmRepository.getProcessedApplicationRequests();//DBManager.getProcessedApplicationRequests();
        for (ApplicationRequest processedApplication : processedApplications) {
            System.out.println("appID: " + processedApplication.getId());
        }
        model.addAttribute("processedApplications", processedApplications);
        return "processedApplications";
    }

    @GetMapping("addApplication")
    public String addApplication(Model model) {
        model.addAttribute("courses"
                , courseRepository.findAll()//DBManager.getAllCourses()
        );
        return "addApplication";
    }

    @PostMapping("add-application")
    public String addApplication(@RequestParam("userName") String userName,
                                 @RequestParam("courseId") Long courseId,
                                 @RequestParam("commentary") String commentary,
                                 @RequestParam("phone") String phone) {
        Course course = courseRepository.findById(courseId).orElse(null);
        //DBManager.addApplication(userName, courseId, commentary, phone, false);
        if (course != null) {
            ApplicationRequest applicationRequest = new ApplicationRequest();
            applicationRequest.setUserName(userName);
            applicationRequest.setCourse(course);
            applicationRequest.setCommentary(commentary);
            applicationRequest.setPhone(phone);
            applicationRequest.setHandled(false);
            crmRepository.save(applicationRequest);
            return "redirect:/crm/home";
        } else {
            return "redirect:/404";
        }
    }

    @GetMapping("details")
    public String details(@RequestParam("id") Long id, Model model) {
        ApplicationRequest applicationRequest = crmRepository.findById(id).orElse(null);//DBManager.getApplicationRequest(id)
        if (applicationRequest != null) {
            model.addAttribute("applicationRequest", applicationRequest);
            return "details";
        }
        else  {
            return "redirect:/404";
        }
    }

    @PostMapping("processed-application")
    public String processedApplication(@RequestParam("id") Long id) {
        ApplicationRequest applicationRequest = crmRepository.findById(id).orElse(null);//DBManager.getApplicationRequest(id);
        if (applicationRequest != null) {
            applicationRequest.setHandled(true);
            crmRepository.save(applicationRequest);//DBManager.updateApplicationRequest(applicationRequest);
            return "redirect:/crm/home";
        }
        else  {
            return "redirect:/404";
        }
    }

    @PostMapping("delete-application")
    public String deleteApplication(@RequestParam("id") Long id) {
        ApplicationRequest applicationRequest = crmRepository.findById(id).orElse(null);
        if (applicationRequest != null) {
            crmRepository.delete(applicationRequest);//DBManager.deleteApplicationRequest(id);
            return "redirect:/crm/home";
        }
        else  {
            return "redirect:/404";
        }
    }
}
