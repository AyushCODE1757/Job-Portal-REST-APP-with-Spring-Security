package com.aayush.springbootrest.repo;

import com.aayush.springbootrest.model.JobPost;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {
    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);
}
//public List<JobPost> getAllJobs(){
//    return jobs;
//
//}
//public void addJob(JobPost job){
//    jobs.add(job);
//    System.out.println(jobs);
//}
//
//public JobPost getJob(int postId) {
//    for (JobPost job : jobs) {
//        if(job.getPostId() == postId){
//            return job;
//        }
//    }
//    return null;
//}
//
//public void updateJob(JobPost jobpost) {
//    for (int i = 0; i < jobs.size(); i++) {
//        if (jobs.get(i).getPostId() == jobpost.getPostId()){
//            jobs.set(i, jobpost);
//        }
//    }
//}
//
//public void deleteJob(int postId) {
//    jobs.removeIf(job -> job.getPostId() == postId);
//}