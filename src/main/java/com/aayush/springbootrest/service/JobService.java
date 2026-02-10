package com.aayush.springbootrest.service;

import com.aayush.springbootrest.model.JobPost;
import com.aayush.springbootrest.repo.JobRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepo repo;
    public void addJob(JobPost job){
        repo.save(job);
    }
    public List<JobPost> getAllJobs(){

        return repo.findAll();
    }


    public JobPost getJob(int i) {
        return repo.findById(i).orElse(new JobPost());
    }

    public void updateJob(JobPost jobpost) {
        repo.save(jobpost);
    }

    public void deleteJob(int postId) {
        repo.deleteById(postId);
    }
    public void load(){
        List<JobPost>jobs = new ArrayList<>(Arrays.asList(
                new JobPost(
                        1,
                        "Java Developer",
                        "Must have good experience in core java",
                        2,
                        List.of("Java", "Spring", "JPA")
                ),
                new JobPost(
                        3,
                        "Frontend Developer",
                        "Experience in building resources",
                        1,
                        List.of("HTML", "CSS", "JavaScript")
                ),
                new JobPost(
                        4,
                        "Data Scientist",
                        "Strong background in machine learning",
                        1,
                        List.of("Python", "Flask")
                ),
                new JobPost(
                        5,
                        "Mobile App Developer",
                        "Experience in building resources",
                        3,
                        List.of("Redux", "Kotlin")
                )

        ));
        repo.saveAll(jobs);
    }

    public List<JobPost> search(String keyword) {
        return repo.findByPostProfileContainingOrPostDescContaining(keyword, keyword);
    }
}
