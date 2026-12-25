.class public final LJ/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/X;


# static fields
.field public static final d:LJ/D;

.field public static final e:Landroid/view/Choreographer;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LJ/D;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJ/D;->d:LJ/D;

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LV2/n;->a:LR2/d;

    iget-object v0, v0, LR2/d;->i:LR2/d;

    new-instance v1, LJ/B;

    const/4 v2, 0x2

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lw2/i;-><init>(ILu2/d;)V

    invoke-static {v0, v1}, LQ2/y;->u(LR2/d;LD2/e;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/Choreographer;

    sput-object v0, LJ/D;->e:Landroid/view/Choreographer;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c(LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LQ2/h;

    invoke-static {p2}, Ld1/S;->m(Lu2/d;)Lu2/d;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, LQ2/h;-><init>(ILu2/d;)V

    invoke-virtual {v0}, LQ2/h;->r()V

    new-instance p2, LJ/C;

    invoke-direct {p2, p1, v0}, LJ/C;-><init>(LD2/c;LQ2/h;)V

    sget-object p1, LJ/D;->e:Landroid/view/Choreographer;

    invoke-virtual {p1, p2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    new-instance p1, LA/J;

    const/4 v1, 0x5

    invoke-direct {p1, v1, p2}, LA/J;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v0, p1}, LQ2/h;->t(LD2/c;)V

    invoke-virtual {v0}, LQ2/h;->q()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->i(Lu2/g;Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1
.end method

.method public final k(Lu2/h;)Lu2/i;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->k(Lu2/g;Lu2/h;)Lu2/i;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lu2/i;)Lu2/i;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p1

    return-object p1
.end method
