import { Component, OnInit } from '@angular/core';
import { DomSanitizer } from '@angular/platform-browser';
import { generateIconSVG, Icon, IconSize } from '@es-iam/fwiam_ftcompbase';
import { ModalData, ModalRef } from '@es-iam/fwiam_ftcompmodal';

@Component({
  selector: 'app-modal-basic',
  templateUrl: './modal-basic.component.html',
  styleUrls: ['./modal-basic.component.scss'],
})
export class ModalBasicComponent {
  public icon = this.sanitizer.bypassSecurityTrustHtml(
    generateIconSVG(IconSize.ExtraLarge, Icon.CancelCircle)
  );

  constructor(
    public config: ModalData,
    public dialog: ModalRef,
    private sanitizer: DomSanitizer
  ) {}

  onClose() {
    this.dialog.close('some value');
  }

  onSuccess() {
    this.dialog.close('Success');
  }
}
