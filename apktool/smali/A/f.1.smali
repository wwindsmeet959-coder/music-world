.class public final LA/f;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lv0/Q;

.field public final synthetic g:LA/a;

.field public final synthetic h:LA/h;

.field public final synthetic i:LA/C;


# direct methods
.method public constructor <init>(Lv0/Q;LA/a;LA/h;LA/C;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LA/f;->f:Lv0/Q;

    iput-object p2, p0, LA/f;->g:LA/a;

    iput-object p3, p0, LA/f;->h:LA/h;

    iput-object p4, p0, LA/f;->i:LA/C;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, LA/f;

    iget-object v1, p0, LA/f;->f:Lv0/Q;

    iget-object v2, p0, LA/f;->g:LA/a;

    iget-object v3, p0, LA/f;->h:LA/h;

    iget-object v4, p0, LA/f;->i:LA/C;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LA/f;-><init>(Lv0/Q;LA/a;LA/h;LA/C;Lu2/d;)V

    iput-object p1, v6, LA/f;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LA/f;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LA/f;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LA/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LA/f;->d:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    iget-object v4, p0, LA/f;->h:LA/h;

    if-eqz v1, :cond_1

    if-eq v1, v3, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    :try_start_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LA/f;->e:Ljava/lang/Object;

    check-cast p1, LQ2/w;

    sget-object v1, LA/F;->a:LA/E;

    iget-object v5, p0, LA/f;->f:Lv0/Q;

    iget-object v6, v5, Lv0/Q;->d:Landroid/view/View;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LA/A;

    invoke-direct {v1, v6}, LA/A;-><init>(Landroid/view/View;)V

    new-instance v6, LA/H;

    iget-object v7, v5, Lv0/Q;->d:Landroid/view/View;

    new-instance v8, LA/e;

    iget-object v9, p0, LA/f;->i:LA/C;

    invoke-direct {v8, v9}, LA/e;-><init>(LA/C;)V

    invoke-direct {v6, v7, v8, v1}, LA/H;-><init>(Landroid/view/View;LA/e;LA/A;)V

    sget-boolean v7, Lz/d;->a:Z

    if-eqz v7, :cond_2

    new-instance v7, LA/d;

    invoke-direct {v7, v4, v1, v2}, LA/d;-><init>(LA/h;LA/A;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {p1, v2, v2, v7, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_2
    iget-object p1, p0, LA/f;->g:LA/a;

    if-eqz p1, :cond_3

    invoke-virtual {p1, v6}, LA/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    iput-object v6, v4, LA/h;->c:LA/H;

    :try_start_1
    iput v3, p0, LA/f;->d:I

    invoke-virtual {v5, v6, p0}, Lv0/Q;->a(LA/H;Lw2/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object v0

    :goto_0
    iput-object v2, v4, LA/h;->c:LA/H;

    throw p1
.end method
