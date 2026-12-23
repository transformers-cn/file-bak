import { Injectable, Injector, ComponentRef, inject } from '@angular/core';
import { Overlay, OverlayRef } from '@angular/cdk/overlay';
import { ComponentPortal } from '@angular/cdk/portal';
import { PopContentComponent } from './pop-content.component';
import { POP_DATA, PopData, PopResult } from './pop-token';

@Injectable({ providedIn: 'root' })
export class PopService {
  private overlay = inject(Overlay);

  open(data: PopData): Promise<PopResult> {
    return new Promise(resolve => {
      const positionStrategy = this.overlay.position()
        .global()
        .centerHorizontally()
        .centerVertically();

      const overlayRef = this.overlay.create({
        positionStrategy,
        hasBackdrop: false,
        panelClass: 'custom-pop-panel'
      });

      const injector = Injector.create({
        providers: [
          { provide: POP_DATA, useValue: data },
          {
            provide: 'POP_CLOSE_CALLBACK',
            useValue: (result: PopResult) => {
              resolve(result);
              overlayRef.dispose();
            }
          }
        ]
      });

      const portal = new ComponentPortal(PopContentComponent, null, injector);
      const componentRef: ComponentRef<PopContentComponent> = overlayRef.attach(portal);

      this.setupWindowChrome(overlayRef, componentRef, data.title, resolve);
    });
  }

  private setupWindowChrome(
    overlayRef: OverlayRef,
    componentRef: ComponentRef<PopContentComponent>,
    title: string,
    resolve: (r: PopResult) => void
  ) {
    const panelEl = overlayRef.overlayElement;
    const wrapper = document.createElement('div');
    wrapper.className = 'pop-window';

    const header = document.createElement('div');
    header.className = 'pop-header';
    header.innerHTML = `
      <span class="pop-title">${title}</span>
      <span class="pop-actions">
        <button data-act="min" title="最小化">—</button>
        <button data-act="max" title="最大化">□</button>
        <button data-act="close" title="关闭">×</button>
      </span>
    `;

    const contentHost = document.createElement('div');
    contentHost.className = 'pop-content';
    contentHost.appendChild(componentRef.location.nativeElement);

    wrapper.appendChild(header);
    wrapper.appendChild(contentHost);
    panelEl.appendChild(wrapper);

    let maximized = false;
    let minimized = false;
    let savedRect: { top: number; left: number; width: number; height: number } | null = null;

    const applyStyle = (top: number, left: number, width: number, height: number) => {
      Object.assign(panelEl.style, {
        top: `${top}px`, left: `${left}px`,
        width: `${width}px`, height: `${height}px`
      });
    };

    const initW = 480, initH = 360;
    const initLeft = Math.max(0, (window.innerWidth - initW) / 2);
    const initTop = Math.max(0, (window.innerHeight - initH) / 2);
    applyStyle(initTop, initLeft, initW, initH);

    const toggleMaximize = () => {
      if (minimized) return;
      if (!maximized) {
        const r = panelEl.getBoundingClientRect();
        savedRect = { top: r.top, left: r.left, width: r.width, height: r.height };
        applyStyle(0, 0, window.innerWidth, window.innerHeight);
        maximized = true;
      } else {
        if (savedRect) applyStyle(savedRect.top, savedRect.left, savedRect.width, savedRect.height);
        maximized = false;
      }
    };

    const toggleMinimize = () => {
      if (!minimized) {
        const r = panelEl.getBoundingClientRect();
        savedRect = { top: r.top, left: r.left, width: r.width, height: r.height };
        panelEl.style.height = '40px';
        panelEl.style.width = '240px';
        panelEl.style.top = `${window.innerHeight - 60}px`;
        panelEl.style.left = `${window.innerWidth - 260}px`;
        contentHost.style.display = 'none';
        minimized = true;
      } else {
        contentHost.style.display = '';
        if (savedRect) applyStyle(savedRect.top, savedRect.left, savedRect.width, savedRect.height);
        minimized = false;
      }
    };

    // 点击 pop 外围自动最小化
    const onDocMouseDown = (ev: MouseEvent) => {
      const target = ev.target;
      if (!(target instanceof Node)) return;
      if (panelEl.contains(target)) return; // 点在 pop 内部
      if (minimized) return;                 // 已经最小化
      toggleMinimize();
    };

    // 延迟挂载，避免打开弹窗的那次点击立即触发最小化
    setTimeout(() => {
      document.addEventListener('mousedown', onDocMouseDown, true);
    }, 0);

    const cleanup = () => {
      document.removeEventListener('mousedown', onDocMouseDown, true);
    };

    header.addEventListener('click', (e: MouseEvent) => {
      const target = e.target;
      if (!(target instanceof HTMLElement)) return;
      const btn = target.closest('[data-act]') as HTMLElement | null;
      const act = btn?.dataset['act'];

      if (act === 'max') toggleMaximize();
      if (act === 'min') toggleMinimize();
      if (act === 'close') {
        cleanup();
        resolve({ action: 'closed' });
        overlayRef.dispose();
      }
    });

    header.addEventListener('mousedown', (e: MouseEvent) => {
      const target = e.target;
      if (!(target instanceof HTMLElement)) return;
      if (target.closest('button')) return;
      if (maximized || minimized) return;

      const startX = e.clientX, startY = e.clientY;
      const rect = panelEl.getBoundingClientRect();
      const startLeft = rect.left, startTop = rect.top;

      const onMove = (ev: MouseEvent) => {
        const newLeft = Math.max(0, startLeft + ev.clientX - startX);
        const newTop = Math.max(0, startTop + ev.clientY - startY);
        panelEl.style.left = `${newLeft}px`;
        panelEl.style.top = `${newTop}px`;
      };
      const onUp = () => {
        document.removeEventListener('mousemove', onMove);
        document.removeEventListener('mouseup', onUp);
      };
      document.addEventListener('mousemove', onMove);
      document.addEventListener('mouseup', onUp);
    });
  }
}