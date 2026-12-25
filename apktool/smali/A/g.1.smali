.class public final LA/g;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LA/a;

.field public final synthetic g:LA/h;

.field public final synthetic h:LA/C;


# direct methods
.method public constructor <init>(LA/a;LA/h;LA/C;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LA/g;->f:LA/a;

    iput-object p2, p0, LA/g;->g:LA/h;

    iput-object p3, p0, LA/g;->h:LA/C;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 4

    new-instance v0, LA/g;

    iget-object v1, p0, LA/g;->h:LA/C;

    iget-object v2, p0, LA/g;->f:LA/a;

    iget-object v3, p0, LA/g;->g:LA/h;

    invoke-direct {v0, v2, v3, v1, p2}, LA/g;-><init>(LA/a;LA/h;LA/C;Lu2/d;)V

    iput-object p1, v0, LA/g;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lv0/Q;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, LA/g;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, LA/g;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, LA/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lv2/a;->d:Lv2/a;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, LA/g;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, LA/g;->e:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Lv0/Q;

    new-instance p1, LA/f;

    iget-object v5, p0, LA/g;->f:LA/a;

    iget-object v6, p0, LA/g;->g:LA/h;

    iget-object v7, p0, LA/g;->h:LA/C;

    const/4 v8, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, LA/f;-><init>(Lv0/Q;LA/a;LA/h;LA/C;Lu2/d;)V

    iput v2, p0, LA/g;->d:I

    invoke-static {p1, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1
.end method
