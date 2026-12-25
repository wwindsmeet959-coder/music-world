.class public final Lf0/o;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final n:LS0/p;


# instance fields
.field public final d:Lg0/a;

.field public final e:Lc0/s;

.field public final f:Le0/b;

.field public g:Z

.field public h:Landroid/graphics/Outline;

.field public i:Z

.field public j:LP0/b;

.field public k:LP0/k;

.field public l:LE2/m;

.field public m:Lf0/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LS0/p;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LS0/p;-><init>(I)V

    sput-object v0, Lf0/o;->n:LS0/p;

    return-void
.end method

.method public constructor <init>(Lg0/a;Lc0/s;Le0/b;)V
    .locals 1

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p0, v0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lf0/o;->d:Lg0/a;

    iput-object p2, p0, Lf0/o;->e:Lc0/s;

    iput-object p3, p0, Lf0/o;->f:Le0/b;

    sget-object p1, Lf0/o;->n:LS0/p;

    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lf0/o;->i:Z

    sget-object p1, Le0/c;->a:LP0/c;

    iput-object p1, p0, Lf0/o;->j:LP0/b;

    sget-object p1, LP0/k;->d:LP0/k;

    iput-object p1, p0, Lf0/o;->k:LP0/k;

    sget-object p1, Lf0/d;->a:Lf0/c;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lf0/a;->g:Lf0/a;

    iput-object p1, p0, Lf0/o;->l:LE2/m;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    return-void
.end method


# virtual methods
.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 16

    move-object/from16 v1, p0

    iget-object v0, v1, Lf0/o;->e:Lc0/s;

    iget-object v2, v0, Lc0/s;->a:Lc0/c;

    iget-object v3, v2, Lc0/c;->a:Landroid/graphics/Canvas;

    move-object/from16 v4, p1

    iput-object v4, v2, Lc0/c;->a:Landroid/graphics/Canvas;

    iget-object v4, v1, Lf0/o;->j:LP0/b;

    iget-object v5, v1, Lf0/o;->k:LP0/k;

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getWidth()I

    move-result v6

    int-to-float v6, v6

    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getHeight()I

    move-result v7

    int-to-float v7, v7

    invoke-static {v6, v7}, Lp3/d;->m(FF)J

    move-result-wide v6

    iget-object v8, v1, Lf0/o;->m:Lf0/b;

    iget-object v9, v1, Lf0/o;->l:LE2/m;

    iget-object v10, v1, Lf0/o;->f:Le0/b;

    iget-object v11, v10, Le0/b;->e:LI0/h;

    invoke-virtual {v11}, LI0/h;->l()LP0/b;

    move-result-object v11

    iget-object v12, v10, Le0/b;->e:LI0/h;

    invoke-virtual {v12}, LI0/h;->n()LP0/k;

    move-result-object v13

    invoke-virtual {v12}, LI0/h;->j()Lc0/r;

    move-result-object v14

    move-object/from16 p1, v14

    invoke-virtual {v12}, LI0/h;->o()J

    move-result-wide v14

    iget-object v1, v12, LI0/h;->f:Ljava/lang/Object;

    check-cast v1, Lf0/b;

    invoke-virtual {v12, v4}, LI0/h;->w(LP0/b;)V

    invoke-virtual {v12, v5}, LI0/h;->y(LP0/k;)V

    invoke-virtual {v12, v2}, LI0/h;->v(Lc0/r;)V

    invoke-virtual {v12, v6, v7}, LI0/h;->z(J)V

    iput-object v8, v12, LI0/h;->f:Ljava/lang/Object;

    invoke-virtual {v2}, Lc0/c;->n()V

    :try_start_0
    invoke-interface {v9, v10}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, Lc0/c;->l()V

    invoke-virtual {v12, v11}, LI0/h;->w(LP0/b;)V

    invoke-virtual {v12, v13}, LI0/h;->y(LP0/k;)V

    move-object/from16 v4, p1

    invoke-virtual {v12, v4}, LI0/h;->v(Lc0/r;)V

    invoke-virtual {v12, v14, v15}, LI0/h;->z(J)V

    iput-object v1, v12, LI0/h;->f:Ljava/lang/Object;

    iget-object v0, v0, Lc0/s;->a:Lc0/c;

    iput-object v3, v0, Lc0/c;->a:Landroid/graphics/Canvas;

    const/4 v0, 0x0

    move-object/from16 v3, p0

    iput-boolean v0, v3, Lf0/o;->g:Z

    return-void

    :catchall_0
    move-exception v0

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object v5, v0

    invoke-virtual {v2}, Lc0/c;->l()V

    invoke-virtual {v12, v11}, LI0/h;->w(LP0/b;)V

    invoke-virtual {v12, v13}, LI0/h;->y(LP0/k;)V

    invoke-virtual {v12, v4}, LI0/h;->v(Lc0/r;)V

    invoke-virtual {v12, v14, v15}, LI0/h;->z(J)V

    iput-object v1, v12, LI0/h;->f:Ljava/lang/Object;

    throw v5
.end method

.method public final forceLayout()V
    .locals 0

    return-void
.end method

.method public final getCanUseCompositingLayer$ui_graphics_release()Z
    .locals 1

    iget-boolean v0, p0, Lf0/o;->i:Z

    return v0
.end method

.method public final getCanvasHolder()Lc0/s;
    .locals 1

    iget-object v0, p0, Lf0/o;->e:Lc0/s;

    return-object v0
.end method

.method public final getOwnerView()Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lf0/o;->d:Lg0/a;

    return-object v0
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    iget-boolean v0, p0, Lf0/o;->i:Z

    return v0
.end method

.method public final invalidate()V
    .locals 1

    iget-boolean v0, p0, Lf0/o;->g:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lf0/o;->g:Z

    invoke-super {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    return-void
.end method

.method public final setCanUseCompositingLayer$ui_graphics_release(Z)V
    .locals 1

    iget-boolean v0, p0, Lf0/o;->i:Z

    if-eq v0, p1, :cond_0

    iput-boolean p1, p0, Lf0/o;->i:Z

    invoke-virtual {p0}, Lf0/o;->invalidate()V

    :cond_0
    return-void
.end method

.method public final setInvalidated(Z)V
    .locals 0

    iput-boolean p1, p0, Lf0/o;->g:Z

    return-void
.end method
