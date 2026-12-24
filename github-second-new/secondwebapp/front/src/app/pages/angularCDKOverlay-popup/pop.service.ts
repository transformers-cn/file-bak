import { Injectable, Injector, ComponentRef, Type, inject } from '@angular/core';
import { Overlay, OverlayRef } from '@angular/cdk/overlay';
import { ComponentPortal } from '@angular/cdk/portal';
import { POP_DATA, POP_CLOSE_CALLBACK, PopData, PopResult } from './pop-token';

@Injectable({ providedIn: 'root' })
export class PopService {
  private overlay = inject(Overlay);
  private currentOverlayRef: OverlayRef | null = null;
  private currentClose: (() => void) | null = null;
  /**
   * open pop
   * @param component your component
   * @param data      transfer data（ @Inject(POP_DATA) ）
   */
  open<T>(component: Type<T>, data: PopData): Promise<PopResult> {
    // close old pop ，open new one
    if (this.currentOverlayRef) {
      this.currentClose?.();
    }

    return new Promise(resolve => {
      const overlayRef = this.overlay.create({
        hasBackdrop: false,
        panelClass: 'custom-pop-panel'
      });

      this.currentOverlayRef = overlayRef;

      const injector = Injector.create({
        providers: [
          { provide: POP_DATA, useValue: data },
          {
            provide: POP_CLOSE_CALLBACK,
            useValue: (result: PopResult) => {
              resolve(result);
              overlayRef.dispose();
            }
          }
        ]
      });

      const portal = new ComponentPortal(component, null, injector);
      const componentRef: ComponentRef<T> = overlayRef.attach(portal);

      this.setupWindowChrome(overlayRef, componentRef, data.title, resolve);

      // save
      this.currentClose = () => {
        resolve({ action: 'closed' });
        overlayRef.dispose();
      };

      // dispose
      overlayRef.detachments().subscribe(() => {
        if (this.currentOverlayRef === overlayRef) {
          this.currentOverlayRef = null;
          this.currentClose = null;
        }
      });
    });
  }
  // open<T>(component: Type<T>, data: PopData): Promise<PopResult> {
  //   console.log('pop open called', component,data);
  //   return new Promise(resolve => {
  //     console.log('open called',component,data);
  //     // const positionStrategy = this.overlay.position()
  //     //   .global()
  //     //   .centerHorizontally()
  //     //   .centerVertically();

  //     const overlayRef = this.overlay.create({
  //       // positionStrategy,
  //       hasBackdrop: false,
  //       // panelClass: 'custom-pop-panel'
  //     });
  //     console.log('overlay created',overlayRef.overlayElement);
  //     const injector = Injector.create({
  //       providers: [
  //         { provide: POP_DATA, useValue: data },
  //         {
  //           provide: POP_CLOSE_CALLBACK,
  //           useValue: (result: PopResult) => {
  //             resolve(result);
  //             overlayRef.dispose();
  //           }
  //         }
  //       ]
  //     });

  //     const portal = new ComponentPortal(component, null, injector);
  //     const componentRef: ComponentRef<T> = overlayRef.attach(portal);
  //     console.log('attached',componentRef,overlayRef.hasAttached());
  //     this.setupWindowChrome(overlayRef, componentRef, data.title, resolve);
  //   });
  // }

// <!-- <div class="a006Pop-modal-header">
//   <span class="popup-title" style="height: 20px;padding-top: 4px;">既契約引用 | 三井住友ファイナンス＆リース SECOND
//     PLUS</span>
//   <button type="button" class="closeBtn" tabindex="-1" (click)="closeResultNav()"></button>
// </div> -->
    private setupWindowChrome<T>(
      overlayRef: OverlayRef,
      componentRef: ComponentRef<T>,
      title: string,
      resolve: (r: PopResult) => void
    ) {
      const panelEl = overlayRef.overlayElement;
      panelEl.style.position = 'fixed';

    const wrapper = document.createElement('div');
    wrapper.className = 'pop-window';
    wrapper.style.cssText = `
      position: fixed;
      display: flex;
      flex-direction: column;
      background: #fff;
      border-radius: 8px;
      box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
      overflow: hidden;
      z-index: 1000;
    `;

      const header = document.createElement('div');
      header.style.cssText = `
        background: linear-gradient(to bottom, #dbeafe, #dbeafe);
        color: black;
        border-bottom: 1px solid #0e3a73;
        padding: 3px 3px 3px; 
        border-radius: 0;
      `;

      const titleEl = document.createElement('span');
      titleEl.textContent = title;
      titleEl.style.cssText = `
        font-size:.75rem;
        line-height: 1.1 !important;
        font-weight: bold;
      `;

      const actions = document.createElement('span');
      actions.style.cssText = 'align-items:center;gap:4px;padding-left:795px';

      const makeBtn = (act: string, text: string, tip: string) => {
        const b = document.createElement('button');
        b.id = act;
        b.dataset['act'] = act;
        b.textContent = text;
        b.title = tip;
        b.style.cssText = `
          border:none;background:transparent;color:black;font-size:16px;
          cursor:pointer;padding:0 6px;line-height:1;
        `;
        return b;
      };

      actions.appendChild(makeBtn('min', '-', '最小化'));
      actions.appendChild(makeBtn('max', '□', '最大化'));
      actions.appendChild(makeBtn('close', '×', '閉じる'));

      panelEl.style.pointerEvents = 'none';
      wrapper.style.pointerEvents = 'auto';

      header.appendChild(titleEl);
      header.appendChild(actions);

      const contentHost = document.createElement('div');
      contentHost.style.cssText = 'flex:1;overflow:auto;min-height:0;';
      contentHost.appendChild(componentRef.location.nativeElement);
      panelEl.classList.add('pop-root');
      panelEl.appendChild(wrapper);

      let maximized = false;
      let minimized = false;
      let savedRect: { top: number; left: number; width: number; height: number } | null = null;

      const applyStyle = (top: number, left: number, width: number, height: number) => {
        wrapper.style.top = `${top}px`;
        wrapper.style.left = `${left}px`;
        wrapper.style.width = `${width}px`;
        wrapper.style.height = `${height}px`;
      };

      const initW = 1200, initH = 800;
      const initLeft = Math.max(0, (window.innerWidth - initW) / 2);
      const initTop = Math.max(0, (window.innerHeight - initH) / 2);
      applyStyle(initTop, initLeft, initW, initH);

      wrapper.appendChild(header);
      wrapper.appendChild(contentHost);

      let saveDivOverflowHeight = (document.getElementById('div-overflow-id') as HTMLElement).style.height;
      console.log('saveDivOverflowHeight:'+saveDivOverflowHeight);

      const toggleMaximize = () => {
        if (minimized) return;
        if (!maximized) {
          const r = wrapper.getBoundingClientRect();
          savedRect = { top: r.top, left: r.left, width: r.width, height: r.height };
          // applyStyle(0, 0, window.innerWidth, window.innerHeight);
          applyStyle(0, 0, window.innerWidth - 15, window.innerHeight);
          actions.style.cssText = 'align-items:center;gap:4px;padding-left:'+`${window.innerWidth - 420}px`;
          // actions.style.paddingLeft = `${window.innerWidth}px`
          (document.getElementById('min') as HTMLButtonElement).style.display='none';
          (document.getElementById('div-overflow-id') as HTMLElement).style.height=`${window.innerHeight - 50}px`;
          maximized = true;
        } else {
          if (savedRect) applyStyle(savedRect.top, savedRect.left, savedRect.width, savedRect.height);
          actions.style.cssText = 'align-items:center;gap:4px;padding-left:795px';
          (document.getElementById('min') as HTMLButtonElement).style.display='';
          (document.getElementById('div-overflow-id') as HTMLElement).style.height=saveDivOverflowHeight;
          maximized = false;
        }
      };
      const toggleMinimize = () => {
        if (!minimized) {
          const r = wrapper.getBoundingClientRect();
          savedRect = { top: r.top, left: r.left, width: r.width, height: r.height };
          wrapper.style.height = '40px';
          wrapper.style.width = '240px';
          wrapper.style.top = `${window.innerHeight - 60}px`;
          wrapper.style.left = `${window.innerWidth - 260}px`;
          contentHost.style.display = 'none';
          minimized = true;
          titleEl.textContent = title.split('|')[0];
          actions.style.cssText = 'align-items:center;gap:4px;padding-left:100px';
          (document.getElementById('max') as HTMLButtonElement).style.display='none';
        } else {
          contentHost.style.display = '';
          if (savedRect) applyStyle(savedRect.top, savedRect.left, savedRect.width, savedRect.height);
          minimized = false;
          titleEl.textContent = title;
          actions.style.cssText = 'align-items:center;gap:4px;padding-left:795px';
          (document.getElementById('max') as HTMLButtonElement).style.display='';
        }
      };
      // const toggleMinimize = () => {
      //   if (!minimized) {
      //     const r = panelEl.getBoundingClientRect();
      //     savedRect = { top: r.top, left: r.left, width: r.width, height: r.height };
      //     // panelEl.style.height = '60px';
      //     // panelEl.style.width = '500px';
      //     panelEl.style.top = `${window.innerHeight - 120}px`;
      //     // panelEl.style.left = `${window.innerWidth - 1100}px`;
      //     contentHost.style.display = 'none';
      //     minimized = true;

      //     // panelEl.style.position = 'absolute';

      //   } else {
      //     contentHost.style.display = '';
      //     if (savedRect) applyStyle(savedRect.top, savedRect.left, savedRect.width, savedRect.height);
      //     minimized = false;

      //     // panelEl.style.position = 'fixed';

      //   }
      // };
      const onDocMouseDown = (ev: MouseEvent) => {
        const target = ev.target;
        if (!(target instanceof Element)) return;
        if (wrapper.contains(target)) return;          // big pop 
        if (target.closest('.pop-root')) return;       // other pop
        if (minimized) return;
        toggleMinimize();
      };
      // const onDocMouseDown = (ev: MouseEvent) => {
      //   // const target = ev.target;
      //   // if (!(target instanceof Node)) return;
      //   // if (panelEl.contains(target)) return;
      //   // if (minimized) return;
      //   // toggleMinimize();
      //   const target = ev.target;
      //   if (!(target instanceof Element)) return;
      //   if (target.closest('.pop-root')) return;
      //   if (minimized) return;
      //   toggleMinimize();        
      // };

      setTimeout(() => {
        document.addEventListener('mousedown', onDocMouseDown, true);
      }, 0);

      overlayRef.detachments().subscribe(() => {
        document.removeEventListener('mousedown', onDocMouseDown, true);
      });

      header.addEventListener('click', (e: MouseEvent) => {
        const target = e.target;
        if (!(target instanceof HTMLElement)) return;
        const btn = target.closest('[data-act]') as HTMLElement | null;
        const act = btn?.dataset['act'];

        if (act === 'max') toggleMaximize();
        if (act === 'min') toggleMinimize();
        if (act === 'close') {
          resolve({ action: 'closed' });
          overlayRef.dispose();
        }
      });

      header.addEventListener('mousedown', (e: MouseEvent) => {
        const target = e.target;
        if (!(target instanceof HTMLElement)) return;
        if (target.closest('button')) return;
        if (maximized || minimized) return;

        e.preventDefault();

        const startX = e.clientX;
        const startY = e.clientY;
        const startLeft = parseFloat(wrapper.style.left) || wrapper.getBoundingClientRect().left;
        const startTop = parseFloat(wrapper.style.top) || wrapper.getBoundingClientRect().top;

        const onMove = (ev: MouseEvent) => {
          const newLeft = Math.max(0, startLeft + ev.clientX - startX);
          const newTop = Math.max(0, startTop + ev.clientY - startY);
          wrapper.style.left = `${newLeft}px`;
          wrapper.style.top = `${newTop}px`;
        };

        const onUp = () => {
          document.removeEventListener('mousemove', onMove);
          document.removeEventListener('mouseup', onUp);
        };

        document.addEventListener('mousemove', onMove);
        document.addEventListener('mouseup', onUp);
      });
      // header.addEventListener('mousedown', (e: MouseEvent) => {
      //   const target = e.target;
      //   if (!(target instanceof HTMLElement)) return;
      //   if (target.closest('button')) return;
      //   if (maximized || minimized) return;

      //   e.preventDefault();

      //   const startX = e.clientX;
      //   const startY = e.clientY;
      //   const startLeft = parseFloat(panelEl.style.left) || panelEl.getBoundingClientRect().left;
      //   const startTop = parseFloat(panelEl.style.top) || panelEl.getBoundingClientRect().top;

      //   const onMove = (ev: MouseEvent) => {
      //     console.log('position:',getComputedStyle(panelEl).position);
      //     console.log('trsnsform:',getComputedStyle(panelEl).transform);
      //     console.log('panel left:',panelEl.style.left,'rect:',panelEl.getBoundingClientRect().left);
      //     console.log(ev.clientX, panelEl.style.left);
      //     const newLeft = Math.max(0, startLeft + ev.clientX - startX);
      //     const newTop = Math.max(0, startTop + ev.clientY - startY);
      //     panelEl.style.left = `${newLeft}px`;
      //     panelEl.style.top = `${newTop}px`;
      //   };

      //   const onUp = () => {
      //     document.removeEventListener('mousemove', onMove);
      //     document.removeEventListener('mouseup', onUp);
      //   };

      //   document.addEventListener('mousemove', onMove);
      //   document.addEventListener('mouseup', onUp);
      // });
    }
}