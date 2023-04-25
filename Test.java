package com.example.demo;


import java.sql.*;
import java.util.*;
import java.util.function.Consumer;

public class Test {

    public static final String URL = "jdbc:mysql://localhost:3306/recipe";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "mariaDBpassword";
    public static final List<Obj> tableInfo = new ArrayList<>();

    public static void main(String[] args) {
        new Test().init();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String sql = "show tables";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            Set<String> tables = new HashSet<>();
            while (rs.next()) {
                System.out.println(rs.getString(1));
                tables.add(rs.getString(1));
            }
            int affectedRows = 0;
            for (Obj obj : tableInfo) {
                if (!tables.contains(obj.getName())) {
                    affectedRows = conn.prepareStatement(obj.getValue()).executeUpdate();
                }
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void init() {
        tableInfo.add(new Obj("ingredient", "CREATE TABLE `ingredient` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `name` varchar(100) DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("recipe", "CREATE TABLE `recipe` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `name` varchar(100) DEFAULT NULL,\n" +
                "  `description` text DEFAULT NULL,\n" +
                "  `instructions` text DEFAULT NULL,\n" +
                "  `servings` int(11) DEFAULT NULL,\n" +
                "  `created_at` datetime DEFAULT NULL,\n" +
                "  `updated_at` datetime DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("tag", "CREATE TABLE `tag` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `name` varchar(50) DEFAULT NULL,\n" +
                "  `created_at` datetime DEFAULT NULL,\n" +
                "  `updated_at` datetime DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("recipe_tag", "CREATE TABLE `recipe_tag` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `recipe_id` int(11) DEFAULT NULL,\n" +
                "  `tag_id` int(11) DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`),\n" +
                "  KEY `recipe_id` (`recipe_id`),\n" +
                "  KEY `tag_id` (`tag_id`),\n" +
                "  CONSTRAINT `recipe_tag_ibfk_1` FOREIGN KEY (`recipe_id`) REFERENCES `recipe` (`id`),\n" +
                "  CONSTRAINT `recipe_tag_ibfk_2` FOREIGN KEY (`tag_id`) REFERENCES `tag` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("users", "CREATE TABLE `users` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `username` varchar(50) DEFAULT NULL,\n" +
                "  `password` varchar(50) DEFAULT NULL,\n" +
                "  `displayname` varchar(50) DEFAULT NULL,\n" +
                "  `isadmin` tinyint(1) DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("favorite", "CREATE TABLE `favorite` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `user_id` int(11) DEFAULT NULL,\n" +
                "  `recipe_id` int(11) DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`),\n" +
                "  KEY `user_id` (`user_id`),\n" +
                "  KEY `recipe_id` (`recipe_id`),\n" +
                "  CONSTRAINT `favorite_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),\n" +
                "  CONSTRAINT `favorite_ibfk_2` FOREIGN KEY (`recipe_id`) REFERENCES `recipe` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("recipe_ingredient", "CREATE TABLE `recipe_ingredient` (\n" +
                "  `recipe_id` int(11) DEFAULT NULL,\n" +
                "  `ingredient_id` int(11) DEFAULT NULL,\n" +
                "  `quantity` int(11) DEFAULT NULL,\n" +
                "  KEY `recipe_id` (`recipe_id`),\n" +
                "  KEY `ingredient_id` (`ingredient_id`),\n" +
                "  CONSTRAINT `recipe_ingredient_ibfk_1` FOREIGN KEY (`recipe_id`) REFERENCES `recipe` (`id`),\n" +
                "  CONSTRAINT `recipe_ingredient_ibfk_2` FOREIGN KEY (`ingredient_id`) REFERENCES `ingredient` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("message", "CREATE TABLE `message` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `sender_id` int(11) DEFAULT NULL,\n" +
                "  `receiver_id` int(11) DEFAULT NULL,\n" +
                "  `recipe_id` int(11) DEFAULT NULL,\n" +
                "  `message` text DEFAULT NULL,\n" +
                "  `created_at` datetime DEFAULT NULL,\n" +
                "  `updated_at` datetime DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`),\n" +
                "  KEY `sender_id` (`sender_id`),\n" +
                "  KEY `receiver_id` (`receiver_id`),\n" +
                "  KEY `recipe_id` (`recipe_id`),\n" +
                "  CONSTRAINT `message_ibfk_1` FOREIGN KEY (`sender_id`) REFERENCES `users` (`id`),\n" +
                "  CONSTRAINT `message_ibfk_2` FOREIGN KEY (`receiver_id`) REFERENCES `users` (`id`),\n" +
                "  CONSTRAINT `message_ibfk_3` FOREIGN KEY (`recipe_id`) REFERENCES `recipe` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("week_dinner", "CREATE TABLE `week_dinner` (\n" +
                "  `id` int(11) NOT NULL,\n" +
                "  `user_id` int(11) DEFAULT NULL,\n" +
                "  `week_id` int(11) DEFAULT NULL,\n" +
                "  `created_at` datetime DEFAULT NULL,\n" +
                "  PRIMARY KEY (`id`),\n" +
                "  KEY `user_id` (`user_id`),\n" +
                "  CONSTRAINT `week_dinner_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("week_day", "CREATE TABLE `week_day` (\n" +
                "  `week_id` int(11) NOT NULL,\n" +
                "  `week_day` int(11) NOT NULL,\n" +
                "  `recipe_id` int(11) DEFAULT NULL,\n" +
                "  PRIMARY KEY (`week_id`,`week_day`),\n" +
                "  KEY `recipe_id` (`recipe_id`),\n" +
                "  CONSTRAINT `week_day_ibfk_1` FOREIGN KEY (`week_id`) REFERENCES `week_dinner` (`id`),\n" +
                "  CONSTRAINT `week_day_ibfk_2` FOREIGN KEY (`recipe_id`) REFERENCES `recipe` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("shopping_list", "CREATE TABLE `shopping_list` (\n" +
                "  `shopping_list_id` int(11) NOT NULL,\n" +
                "  `week_id` int(11) DEFAULT NULL,\n" +
                "  `user_id` int(11) DEFAULT NULL,\n" +
                "  `created_at` datetime DEFAULT NULL,\n" +
                "  `updated_at` datetime DEFAULT NULL,\n" +
                "  PRIMARY KEY (`shopping_list_id`),\n" +
                "  KEY `week_id` (`week_id`),\n" +
                "  KEY `user_id` (`user_id`),\n" +
                "  CONSTRAINT `shopping_list_ibfk_1` FOREIGN KEY (`week_id`) REFERENCES `week_dinner` (`id`),\n" +
                "  CONSTRAINT `shopping_list_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("shopping_list_item", "CREATE TABLE `shopping_list_item` (\n" +
                "  `shopping_list_item_id` int(11) NOT NULL,\n" +
                "  `ingredient_id` int(11) DEFAULT NULL,\n" +
                "  `quantity` int(11) DEFAULT NULL,\n" +
                "  `shopping_list_id` int(11) DEFAULT NULL,\n" +
                "  PRIMARY KEY (`shopping_list_item_id`),\n" +
                "  KEY `ingredient_id` (`ingredient_id`),\n" +
                "  KEY `shopping_list_id` (`shopping_list_id`),\n" +
                "  CONSTRAINT `shopping_list_item_ibfk_1` FOREIGN KEY (`ingredient_id`) REFERENCES `ingredient` (`id`),\n" +
                "  CONSTRAINT `shopping_list_item_ibfk_2` FOREIGN KEY (`shopping_list_id`) REFERENCES `shopping_list` (`shopping_list_id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
        tableInfo.add(new Obj("week_recipe", "CREATE TABLE `week_recipe` (\n" +
                "  `recipe_id` int(11) DEFAULT NULL,\n" +
                "  KEY `recipe_id` (`recipe_id`),\n" +
                "  CONSTRAINT `week_recipe_ibfk_1` FOREIGN KEY (`recipe_id`) REFERENCES `recipe` (`id`)\n" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb3"));
    }

    class Obj {
        String name;
        String value;

        public Obj(String name, String value) {
            this.name = name;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }

}
