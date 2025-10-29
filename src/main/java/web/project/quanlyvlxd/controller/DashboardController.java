package web.project.quanlyvlxd.controller;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import web.project.quanlyvlxd.model.MaterialType;
import web.project.quanlyvlxd.model.Supplier;
import web.project.quanlyvlxd.service.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Controller
public class DashboardController {
    @Autowired
    private MaterialService materialService;
    @Autowired
    private MaterialTypeService materialTypeService;
    @Autowired
    private SupplierService supplierService;
    @Autowired
    private ExportInvoiceService exportInvoiceService;
    @Autowired
    private ImportInvoiceService importInvoiceService;
    @RequestMapping({"/", "/dashboard"})
    public String home(HttpSession httpSession, Model model){
        if(httpSession.getAttribute("username") == null) {
            return "redirect:/login";
        }
        model.addAttribute("materials", materialService.findAll());
        model.addAttribute("materialtypes", materialTypeService.findAll());
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        model.addAttribute("exportinvoices", exportInvoiceService.findAll());
        model.addAttribute("importinvoices", importInvoiceService.findAll());
        model.addAttribute("materialtypes_numbers", getMaterialTypes());
        model.addAttribute("supplier_matterialtypes", getSuppliers());
        return "dashboard/index";
    }

    public List<List<Object>> getMaterialTypes(){
        List<MaterialType> materialTypes = materialTypeService.findAll();
        List<List<Object>> materialTypesTotal = new ArrayList<>();
        for (MaterialType materialType : materialTypes) {
            materialTypesTotal.add(Arrays.asList(materialType.getName(), materialType.getMaterials().size()));
        }
        return materialTypesTotal;
    }

    public List<List<Object>> getSuppliers(){
        List<Supplier> suppliers = supplierService.getAllSuppliers();
        List<List<Object>> supplierTotal = new ArrayList<>();
        for (Supplier supplier : suppliers) {
            supplierTotal.add(Arrays.asList(supplier.getName(), supplier.getMaterialTypes().size()));
        }
        return supplierTotal;
    }
}
