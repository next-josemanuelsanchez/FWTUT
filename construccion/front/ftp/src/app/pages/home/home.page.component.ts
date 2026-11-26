import { Saludo } from '../models/saludo';
import { Component } from '@angular/core';
import { UntypedFormBuilder, UntypedFormControl, Validators } from '@angular/forms';
import { AccordionSize } from '@es-iam/fwiam_ftcompacordeon';
import { Icon } from '@es-iam/fwiam_ftcompbase';
import { HintStatus } from '@es-iam/fwiam_ftcomphint';
import { environment } from 'src/environments/environment';
import {
  CallbackModel,
  HeaderModel,
  SelectionModeEnum,
  TableDataModel,
} from '@es-iam/fwiam_ftcomptabla';

@Component({
  selector: 'app-home-page',
  templateUrl: 'home.page.component.html',
})
export class HomePageComponent {
  acodeonSize = AccordionSize;
  icons = Icon;
  source:any=null;
  backendService:string='';

  public statusHint = HintStatus.Invalid;

  formControl = new UntypedFormControl(null, Validators.required);

  public editForm = this.fb.group({
    login: [
      null,
      [
        Validators.maxLength(10),
        Validators.pattern(
          '^[a-zA-Z0-9!$&*+=?^_`{|}~.-]+@[a-zA-Z0-9-]+(?:\\.[a-zA-Z0-9-]+)*$|^[_.@A-Za-z0-9-]+$'
        ),
      ],
    ],
    email: [null, Validators.email],
    options: [null, Validators.required],
    comentario: [null, Validators.maxLength(50)],
  });

  public optionsItems = [
    { id: 1, option: 'option-item-1' },
    { id: 2, option: 'option-item-2' },
    { id: 3, option: 'option-item-3' },
    { id: 4, option: 'option-item-4' },
    { id: 5, option: 'option-item-5' },
  ];

  testCallback = (e: any) => {
    console.log('IN TEST CALLBACK');
    console.log(e);
  };

  testCallbackTwo = (e: any) => {
    console.log('IN TEST CALLBACK-2');
    console.log(e);
  };

  selectionModeMULTIPLE = SelectionModeEnum.MULTIPLE;
  selectionModeNONE = SelectionModeEnum.NONE;

  mensajes: Saludo[] = [];
  tableDateSingleMessages: TableDataModel;

  customMessageAlert = "No existen mensajes pendientes de mostrar";
  customTitleAlert = "Mensajes recibidos";

  lista = [
    {
      key: 'Test - 1',
      name: 'Name User - 1',
      age: '30',
      info: 'other information 1',
    },
    {
      key: 'Test - 2',
      name: 'Name User - 2',
      age: '30',
      info: 'other information 2',
    },
    {
      key: 'Test - 3',
      name: 'Name User - 3',
      age: '30',
      info: 'other information 3',
    },
    {
      key: 'Test - 4',
      name: 'Name User - 4',
      age: '30',
      info: 'other information 4',
    },
    {
      key: 'Test - 5',
      name: 'Name User - 5',
      age: '30',
      info: 'other information 5',
    },
    {
      key: 'Test - 6',
      name: 'Name User - 6',
      age: '30',
      info: 'other information 6',
    },
    {
      key: 'Test - 7',
      name: 'Name User - 7',
      age: '30',
      info: 'other information 7',
    },
    {
      key: 'Test - 8',
      name: 'Name User - 8',
      age: '30',
      info: 'other information 8',
    },
    {
      key: 'Test - 9',
      name: 'Name User - 9',
      age: '30',
      info: 'other information 9',
    },
    {
      key: 'Test - 10',
      name: 'Name User - 10',
      age: '30',
      info: 'other information 10',
    },
    {
      key: 'Test - 11',
      name: 'Name User - 11',
      age: '30',
      info: 'other information 11',
    },
    {
      key: 'Test - 12',
      name: 'Name User - 12',
      age: '30',
      info: 'other information 12',
    },
    {
      key: 'Test - 13',
      name: 'Name User - 13',
      age: '30',
      info: 'other information 13',
    },
    {
      key: 'Test - 14',
      name: 'Name User - 14',
      age: '30',
      info: 'other information 14',
    },
    {
      key: 'Test - 15',
      name: 'Name User - 15',
      age: '30',
      info: 'other information 15',
    },
    {
      key: 'Test - 16',
      name: 'Name User - 16',
      age: '30',
      info: 'other information 16',
    },
    {
      key: 'Test - 17',
      name: 'Name User - 17',
      age: '30',
      info: 'other information 17',
    },
    {
      key: 'Test - 18',
      name: 'Name User - 18',
      age: '30',
      info: 'other information 18',
    },
    {
      key: 'Test - 19',
      name: 'Name User - 19',
      age: '30',
      info: 'other information 19',
    },
    {
      key: 'Test - 20',
      name: 'Name User - 20',
      age: '30',
      info: 'other information 20',
    },
    {
      key: 'Test - 21',
      name: 'Name User - 21',
      age: '30',
      info: 'other information 21',
    },
    {
      key: 'Test - 22',
      name: 'Name User - 22',
      age: '30',
      info: 'other information 22',
    },
    {
      key: 'Test - 23',
      name: 'Name User - 23',
      age: '30',
      info: 'other information 23',
    },
  ];

  tableDateAll = new TableDataModel(
    this.lista,
    this.lista.length,
    [
      new HeaderModel('id', 15, 0, false),
      new HeaderModel('user', 40, 0, true),
      new HeaderModel('age', 15, 700, false),
      new HeaderModel('other', 40, 1000, false),
    ],
    [
      new CallbackModel(this.testCallback, Icon.Crop, 'Item Menu'),
      new CallbackModel(this.testCallbackTwo, Icon.Group, 'Item Menu - 2'),
    ]
  );

  tableDateSingle = new TableDataModel(
    this.lista,
    this.lista.length,
    [
      new HeaderModel('id', 15, 0, false, false, false),
      new HeaderModel('user', 40, 0, true, false, false),
      new HeaderModel('age', 15, 700, false, false, false),
      new HeaderModel('other', 40, 1000, false, false, false),
    ],
    []
  );

  constructor(private fb: UntypedFormBuilder) {
    this.tableDateSingleMessages = new TableDataModel(
      this.mensajes,
      this.mensajes.length,
      [
        new HeaderModel('Fecha', 20, 0, false, false, false),
        new HeaderModel('Mensaje', 80, 1000, false, false, false),
      ],
      []
    );
  }

  ngOnInit(): void {
    
	 this.source = new EventSource(this.backendService);
      this.source.addEventListener('message', message => {
        console.log(message.data);
        var saludo:Saludo=JSON.parse(message.data);
        this.mensajes.push(saludo);
        this.tableDateSingleMessages.records = this.mensajes;
        this.tableDateSingleMessages.totalRecords = this.mensajes.length;
        this.tableDateSingleMessages = { ...this.tableDateSingleMessages };
      });

  } 

	ngOnDestroy(): void {
		this.source.close();
  } 
}
