package org.example;

import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import spark.Request;
import spark.Response;

import static spark.Spark.*;


@Slf4j//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("hello");

        Gson gson = new Gson();

        int SERVER_PORT=8080;
        port(SERVER_PORT);

        get("/hello", (req, res) -> "Hello World");

        get("/put",(Request, Response)-> "put method");

        get("/status",(Request,Response)->"server is running");

//        get("/user",(req,res)->{
//
//            try {
//                int age = Integer.parseInt(req.queryParams("age"));
//                res.status(201);
//                return "User age : "+age;
//            } catch (NumberFormatException exception) {
//                res.status(400);
//                return "invalid";
//            }
//
//        });

        get("/user",(req,res)->{

                int age = Integer.parseInt(req.queryParams("age"));
                res.status(201);
                return "User age : "+age;

        });

        get("/url", (req, res) -> {

            String url = req.url();

            System.out.println("Requested URL: " + url);


            return url;
        });

        post("/error",(req,res)->{
            throw new Exception("error occured");
        });

        get("/port",(Request,Response)->"port running on : "+SERVER_PORT);

        get("/user",(req,res)->{
            String name = req.queryParams("name");
            String age = req.queryParams("age");
            return "name : "+ name + " and age :"+age;
        });

        get("/user/:name",(req,res)->{
            String name = req.params(":name");
            return name;
        });
        post("/users", (req, res) -> {

            System.out.println("POST endpoint called!");

            System.out.println("Request Body: " + req.body());

            User user = gson.fromJson(req.body(), User.class);

            System.out.println("Name: " + user.getName());
            System.out.println("Age: " + user.getAge());

            res.status(201);
            res.type("application/json");

            return gson.toJson(user);
        });

        get("/product",(req,res)->{
            log.info("product called");
            String body = req.body();
            Product product = gson.fromJson(body, Product.class);

            System.out.println(product);

            log.info(product.getProductId());
            log.info(product.getProductName());
            log.info(""+product.getProductQuantity());

            res.status(200);
            res.body(gson.toJson(product));
            return gson.toJson(product);
//            return null;
        });

        before((request, response) -> {
            log.info("url = "+request.url());
            log.info("path info = " +request.pathInfo());
            log.info("type = " +request.contentType());
        });
//        before((request, response) -> {
//            halt(401,"not allowed");
//        });
        after((request, response) -> {
            System.out.println("bye...bye");
        });

        exception(Exception.class,(exception,req,res)->{
            res.status(500);
            res.body(exception.getMessage());
            return;
        });
    }
}