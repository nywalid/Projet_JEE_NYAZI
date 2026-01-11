import {Component, OnInit} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {CommonModule, NgForOf} from '@angular/common';

@Component({
  selector: 'app-products',
  imports: [
    NgForOf,
    CommonModule
  ],
  templateUrl: './products.component.html',
  styleUrl: './products.component.css'
})
export class ProductsComponent implements OnInit{
  products : any;
  constructor(private http:HttpClient ) {
  }
  ngOnInit() {
    this.http.get("http://localhost:8888/INVENTORY-SERVICE/api/products").subscribe({
      next:(data)=>{
        this.products=data;
      },
      error:(err)=>{}
    });
  }

}
