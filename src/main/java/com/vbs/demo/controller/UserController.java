package com.vbs.demo.controller;

import com.vbs.demo.dto.DisplayDto;
import com.vbs.demo.dto.FreezeRequest;
import com.vbs.demo.dto.LoginDto;
import com.vbs.demo.dto.UpdateDto;
import com.vbs.demo.models.History;
import com.vbs.demo.models.Transaction;
import com.vbs.demo.models.User;
import com.vbs.demo.repositories.HistoryRepo;
import com.vbs.demo.repositories.TransactionRepo;
import com.vbs.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    UserRepo userRepo;

    @Autowired
    HistoryRepo historyRepo;

    @Autowired
    TransactionRepo transactionRepo;

    @PostMapping("/register")
    public String register(@RequestBody User user)
    {
        if (userRepo.findByUsername(user.getUsername()) != null) {
            return "Username already exists";
        }

        if (userRepo.findByEmail(user.getEmail()) != null) {
            return "Email already exists";
        }

        userRepo.save(user);

        History history = new History();
        history.setDescription("User " + user.getUsername() + " (ID: " + user.getId() + ") registered");
        historyRepo.save(history);

        return "Successfully Registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto u)
    {
        User user = userRepo.findByUsername(u.getUsername());

        if (user==null)
        {
            return "User not found";
        }
        if (user.isFrozen())
        {
            return "Account is frozen. Contact the administrator.";
        }
        if (!u.getPassword().equals(user.getPassword()))
        {
            return "Password Incorrect";
        }
        if(!u.getRole().equals(user.getRole()))
        {
            return "Role Incorrect";
        }
        return String.valueOf(user.getId());
    }

    @GetMapping("/get-details/{id}")
    public DisplayDto display(@PathVariable int id)
    {
        User user = userRepo.findById(id)
                .orElseThrow(()->new RuntimeException("User not found"));
        DisplayDto displayDto = new DisplayDto();
        displayDto.setUsername(user.getUsername());
        displayDto.setBalance(user.getBalance());
        return displayDto;

    }

    @PostMapping("/update")
    public String update(@RequestBody UpdateDto obj)
    {
        User user = userRepo.findById(obj.getId())
                .orElseThrow(()->new RuntimeException("Not found"));
        if(obj.getKey().equalsIgnoreCase("name"))
        {
            if(user.getName().equals(obj.getValue())) return "Cannot Be Same";
            user.setName(obj.getValue());
        }
        else if(obj.getKey().equalsIgnoreCase("password"))
        {
            if(user.getPassword().equals(obj.getValue())) return "Cannot Be Same";
            user.setPassword(obj.getValue());
        }
        else if(obj.getKey().equalsIgnoreCase("email"))
        {
            if(user.getEmail().equals(obj.getValue())) return "Cannot Be Same";
            User user2 = userRepo.findByEmail(obj.getValue());
            if(user2 != null) return "Email Already Exists";
            user.setEmail(obj.getValue());
        }
        else
        {
            return "Invalid Key";
        }
        userRepo.save(user);

        History h1 = new History();
        h1.setDescription("User " + user.getUsername() + " (ID: " + user.getId() + ") updated " + obj.getKey());
        historyRepo.save(h1);

        return "Updated Successfully";
    }

    @PostMapping("/add/{adminId}")
    public String add(@RequestBody User user,@PathVariable int adminId)
    {

        if (userRepo.findByUsername(user.getUsername()) != null) {
            return "Username already exists";
        }

        if (userRepo.findByEmail(user.getEmail()) != null) {
            return "Email already exists";
        }

        userRepo.save(user);

        History h1 = new History();
        h1.setDescription("Admin " + getAdminUsername(adminId) + " (ID: " + adminId + ") created user "
                + user.getUsername() + " (ID: " + user.getId() + ")");
        historyRepo.save(h1);

        if(user.getBalance()>0)
        {
            Transaction t = new Transaction();
            t.setAmount(user.getBalance());
            t.setCurrBalance(user.getBalance());
            t.setDescription("Rs "+user.getBalance()+" Deposit Successful");
            t.setUserId(user.getId());
            transactionRepo.save(t);
        }

        return "Added Successfully";
    }

    @GetMapping("/users")
    public List<User> getAllUsers(@RequestParam String sortBy,@RequestParam String order)
    {
        Sort sort;
        if(order.equalsIgnoreCase("desc"))
        {
            sort = Sort.by(sortBy).descending();
        }
        else
        {
            sort = Sort.by(sortBy).ascending();
        }

        return userRepo.findAllByRole("customer",sort);
    }

    @GetMapping("/users/{keyword}")
    public List<User> getUsers(@PathVariable String keyword)
    {
        return userRepo.findByUsernameContainingIgnoreCaseAndRole(keyword,"customer");
    }

    @PutMapping("/users/{id}/freeze")
    public String setAccountFrozen(@PathVariable int id, @RequestBody FreezeRequest request)
    {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!user.getRole().equalsIgnoreCase("customer")) {
            return "Only customer accounts can be frozen";
        }

        user.setFrozen(request.isFrozen());
        userRepo.save(user);

        History history = new History();
        history.setDescription("Admin " + getAdminUsername(request.getAdminId()) + " (ID: " + request.getAdminId()
                + ") " + (request.isFrozen() ? "froze" : "unfroze") + " user "
                + user.getUsername() + " (ID: " + user.getId() + ")");
        historyRepo.save(history);
        return request.isFrozen() ? "Account frozen" : "Account unfrozen";
    }

    @DeleteMapping("delete-user/{userId}/admin/{adminId}")
    public String delete(@PathVariable int userId,@PathVariable int adminId)
    {
        User user = userRepo.findById(userId)
                .orElseThrow(()->new RuntimeException("Not Found"));
        if(user.getBalance()>0)
        {
            return "Please empty account to delete";
        }
        String adminUsername = getAdminUsername(adminId);
        userRepo.delete(user);
        History h1 = new History();
        h1.setDescription("Admin " + adminUsername + " (ID: " + adminId + ") deleted user "
                + user.getUsername() + " (ID: " + user.getId() + ")");
        historyRepo.save(h1);

        return "User Deleted Successfully";
    }

    String getAdminUsername(int adminId) {
        User admin = userRepo.findById(adminId).orElse(null);
        if (admin == null || !admin.getRole().equalsIgnoreCase("admin")) {
            return "Unknown admin";
        }
        return admin.getUsername();
    }

}
