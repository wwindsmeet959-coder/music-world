.class public final Lv0/Q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQ2/w;


# instance fields
.field public final d:Landroid/view/View;

.field public final e:LJ0/x;

.field public final f:LQ2/w;

.field public final g:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Landroid/view/View;LJ0/x;LQ2/w;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/Q;->d:Landroid/view/View;

    iput-object p2, p0, Lv0/Q;->e:LJ0/x;

    iput-object p3, p0, Lv0/Q;->f:LQ2/w;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lv0/Q;->g:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method


# virtual methods
.method public final a(LA/H;Lw2/c;)V
    .locals 5

    instance-of v0, p2, Lv0/O;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lv0/O;

    iget v1, v0, Lv0/O;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lv0/O;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Lv0/O;

    invoke-direct {v0, p0, p2}, Lv0/O;-><init>(Lv0/Q;Lw2/c;)V

    :goto_0
    iget-object p2, v0, Lv0/O;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lv0/O;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-eq v2, v3, :cond_1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, Lv0/Q;->g:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v2, Lv/M;

    const/4 v4, 0x3

    invoke-direct {v2, p1, p0, v4}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p1, Lv0/P;

    const/4 v4, 0x0

    invoke-direct {p1, p0, v4}, Lv0/P;-><init>(Lv0/Q;Lu2/d;)V

    iput v3, v0, Lv0/O;->f:I

    new-instance v3, LV/t;

    invoke-direct {v3, v2, p2, p1, v4}, LV/t;-><init>(LD2/c;Ljava/util/concurrent/atomic/AtomicReference;LD2/e;Lu2/d;)V

    invoke-static {v3, v0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-void

    :cond_3
    :goto_1
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method

.method public final n()Lu2/i;
    .locals 1

    iget-object v0, p0, Lv0/Q;->f:LQ2/w;

    invoke-interface {v0}, LQ2/w;->n()Lu2/i;

    move-result-object v0

    return-object v0
.end method
