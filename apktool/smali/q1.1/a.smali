.class public final Lq1/a;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public final synthetic e:LT2/A;

.field public final synthetic f:LJ/o0;


# direct methods
.method public constructor <init>(LT2/A;LJ/o0;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lq1/a;->e:LT2/A;

    iput-object p2, p0, Lq1/a;->f:LJ/o0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 2

    new-instance p1, Lq1/a;

    iget-object v0, p0, Lq1/a;->e:LT2/A;

    iget-object v1, p0, Lq1/a;->f:LJ/o0;

    invoke-direct {p1, v0, v1, p2}, Lq1/a;-><init>(LT2/A;LJ/o0;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lq1/a;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lq1/a;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lq1/a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lq1/a;->d:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p1, LJ/R0;

    iget-object v1, p0, Lq1/a;->f:LJ/o0;

    const/4 v3, 0x3

    invoke-direct {p1, v1, v3}, LJ/R0;-><init>(LJ/o0;I)V

    iput v2, p0, Lq1/a;->d:I

    iget-object v1, p0, Lq1/a;->e:LT2/A;

    invoke-virtual {v1, p1, p0}, LT2/A;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    return-object v0
.end method
