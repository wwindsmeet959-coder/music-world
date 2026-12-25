.class public final Lr/I;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lr/n0;


# direct methods
.method public constructor <init>(Lr/n0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/I;->f:Lr/n0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance v0, Lr/I;

    iget-object v1, p0, Lr/I;->f:Lr/n0;

    invoke-direct {v0, v1, p2}, Lr/I;-><init>(Lr/n0;Lu2/d;)V

    iput-object p1, v0, Lr/I;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/C;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/I;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/I;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/I;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/I;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/I;->e:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Lo0/C;

    new-instance p1, Lp0/c;

    invoke-direct {p1}, Lp0/c;-><init>()V

    new-instance v6, LC/H;

    iget-object v4, p0, Lr/I;->f:Lr/n0;

    const/4 v1, 0x4

    invoke-direct {v6, v4, p1, v1}, LC/H;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v7, LA/w;

    const/16 v1, 0x1a

    invoke-direct {v7, p1, v4, v1}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance v8, Lr/H;

    const/4 v1, 0x0

    invoke-direct {v8, v4, v1}, Lr/H;-><init>(Lr/n0;I)V

    new-instance v9, Lr/H;

    const/4 v1, 0x1

    invoke-direct {v9, v4, v1}, Lr/H;-><init>(Lr/n0;I)V

    new-instance v10, LG/o;

    const/4 v1, 0x2

    invoke-direct {v10, p1, v4, v1}, LG/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p1, Lr/G;

    const/4 v11, 0x0

    move-object v3, p1

    invoke-direct/range {v3 .. v11}, Lr/G;-><init>(Lr/n0;Lo0/C;LC/H;LA/w;Lr/H;Lr/H;LG/o;Lu2/d;)V

    iput v2, p0, Lr/I;->d:I

    invoke-static {p1, p0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
