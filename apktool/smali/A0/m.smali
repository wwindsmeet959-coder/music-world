.class public final LA0/m;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LJ/j0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, LJ/W;->i:LJ/W;

    invoke-static {v0, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, LA0/m;->a:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;LB0/o;Lu2/i;Ljava/util/function/Consumer;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "LB0/o;",
            "Lu2/i;",
            "Ljava/util/function/Consumer<",
            "Landroid/view/ScrollCaptureTarget;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x1

    const/4 v1, 0x0

    new-instance v9, LL/d;

    const/16 v2, 0x10

    new-array v2, v2, [LA0/n;

    invoke-direct {v9, v2}, LL/d;-><init>([Ljava/lang/Object;)V

    invoke-virtual {p2}, LB0/o;->a()LB0/n;

    move-result-object p2

    new-instance v10, LA0/l;

    const-string v8, "add(Ljava/lang/Object;)Z"

    const/16 v4, 0x8

    const/4 v3, 0x1

    const-class v5, LL/d;

    const-string v7, "add"

    move-object v2, v10

    move-object v6, v9

    invoke-direct/range {v2 .. v8}, LE2/a;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p2, v1, v10}, Landroid/support/v4/media/session/b;->d0(LB0/n;ILA0/l;)V

    const/4 p2, 0x2

    new-array p2, p2, [LD2/c;

    sget-object v2, LA0/f;->g:LA0/f;

    aput-object v2, p2, v1

    sget-object v1, LA0/f;->h:LA0/f;

    aput-object v1, p2, v0

    new-instance v1, Lt2/a;

    invoke-direct {v1, p2}, Lt2/a;-><init>([LD2/c;)V

    invoke-virtual {v9, v1}, LL/d;->q(Ljava/util/Comparator;)V

    invoke-virtual {v9}, LL/d;->l()Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    iget p2, v9, LL/d;->f:I

    sub-int/2addr p2, v0

    iget-object v1, v9, LL/d;->d:[Ljava/lang/Object;

    aget-object p2, v1, p2

    :goto_0
    check-cast p2, LA0/n;

    if-nez p2, :cond_1

    return-void

    :cond_1
    invoke-static {p3}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object p3

    new-instance v1, LA0/h;

    iget-object v2, p2, LA0/n;->a:LB0/n;

    iget-object v3, p2, LA0/n;->c:LP0/i;

    invoke-direct {v1, v2, v3, p3, p0}, LA0/h;-><init>(LB0/n;LP0/i;LV2/c;LA0/m;)V

    iget-object p2, p2, LA0/n;->d:Lu0/Z;

    invoke-static {p2}, Ls0/W;->g(Ls0/r;)Ls0/r;

    move-result-object p3

    invoke-interface {p3, p2, v0}, Ls0/r;->u(Ls0/r;Z)Lb0/d;

    move-result-object p2

    iget p3, v3, LP0/i;->a:I

    iget v0, v3, LP0/i;->b:I

    invoke-static {p3, v0}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v4

    invoke-static {p2}, Lm0/d;->d0(Lb0/d;)LP0/i;

    move-result-object p2

    invoke-static {p2}, Lc0/p;->B(LP0/i;)Landroid/graphics/Rect;

    move-result-object p2

    new-instance p3, Landroid/graphics/Point;

    const/16 v0, 0x20

    shr-long v6, v4, v0

    long-to-int v0, v6

    const-wide v6, 0xffffffffL

    and-long/2addr v4, v6

    long-to-int v2, v4

    invoke-direct {p3, v0, v2}, Landroid/graphics/Point;-><init>(II)V

    invoke-static {p1, p2, p3, v1}, LA0/a;->f(Landroid/view/View;Landroid/graphics/Rect;Landroid/graphics/Point;Landroid/view/ScrollCaptureCallback;)Landroid/view/ScrollCaptureTarget;

    move-result-object p1

    invoke-static {v3}, Lc0/p;->B(LP0/i;)Landroid/graphics/Rect;

    move-result-object p2

    invoke-static {p1, p2}, LA0/a;->w(Landroid/view/ScrollCaptureTarget;Landroid/graphics/Rect;)V

    invoke-interface {p4, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    return-void
.end method
