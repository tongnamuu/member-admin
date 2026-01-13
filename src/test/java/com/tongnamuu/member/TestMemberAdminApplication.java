package com.tongnamuu.member;

import org.springframework.boot.SpringApplication;

public class TestMemberAdminApplication {

	public static void main(String[] args) {
		SpringApplication.from(MemberAdminApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
