package com.chirag.XMLCreateUsingDom;

import java.io.File;
import java.util.Scanner;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class XMLCreateUsingDom {

	private static Scanner s;

	public static void main(String[] args) {
		s = new Scanner(System.in);
		String n;
		String l;
		try {

			DocumentBuilderFactory dbfactory = DocumentBuilderFactory.newInstance();
			DocumentBuilder dbuilder = dbfactory.newDocumentBuilder();
			Document doc = dbuilder.newDocument();

			
			Element root = doc.createElement("Employees");
			doc.appendChild(root);

			for(int i=1;i<=2;i++)
			{
				System.out.println("Enter Name : ");
				n=s.nextLine();
				System.out.println("Enter Mobile Number : ");
				l=s.nextLine();
				Element employee = doc.createElement("Employee");
				root.appendChild(employee);

				Element name = doc.createElement("Name");
				name.appendChild(doc.createTextNode(n));
				employee.appendChild(name);

				Element mobile = doc.createElement("Mobile");
				mobile.appendChild(doc.createTextNode(l));
				employee.appendChild(mobile);

	
			}
						TransformerFactory tffactory = TransformerFactory.newInstance();
			Transformer transform = tffactory.newTransformer();
			DOMSource source = new DOMSource(doc);

			StreamResult result = new StreamResult(
					new File("E:\\Workplace\\Assignment\\XMLCreateUsingDom\\Employee1.xml"));
			transform.transform(source, result);

			StreamResult consolresult = new StreamResult(System.out);
			transform.transform(source, consolresult);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
