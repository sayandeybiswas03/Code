import { Component, OnInit } from '@angular/core';
import { FormGroup, FormControl } from '../../../node_modules/@angular/forms';

@Component({
  selector: 'app-home-component',
  templateUrl: './home-component.component.html',
  styleUrls: ['./home-component.component.css']
})
export class HomeComponentComponent implements OnInit {
displayForm: any;

  constructor() { }

  ngOnInit(): void {
  }

  activeSection: string | null = null;

  showSection(section: string) {
    this.activeSection = section;
  }

}
