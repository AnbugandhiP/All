package com.example.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.example.models.*;
import java.util.*;

@Path("/students")
@Produces(MediaType.APPLICATION_JSON)
public class StudentResource {

    private final Map<Long, Student> studentDB = new HashMap<>();
    private long nextId = 1;

    @POST
    @Path("/addStudent")
    @Consumes(MediaType.APPLICATION_JSON)
    public Student addStudent(Student student) {
        student.setId(nextId++);
        studentDB.put(student.getId(), student);
        return student;
    }

    @GET
    @Path("/getAllStudents")
    public Collection<Student> getAllStudents() {
        return studentDB.values();
    }

    @GET
    @Path("/getStudentById/{id}")
    public Student getStudentById(@PathParam("id") int id) {
        return studentDB.get(id);
    }

    @DELETE
    @Path("/removeStudentById/{id}")
    public String removeStudentById(@PathParam("id") int id) {
        Student removed = studentDB.remove(id);
        return removed != null ? "Removed student with ID " + id : "Student not found";
    }
}
