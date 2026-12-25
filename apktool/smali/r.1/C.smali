.class public final Lr/C;
.super Lw2/h;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public e:LE2/t;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LD2/c;

.field public final synthetic i:LD2/e;

.field public final synthetic j:LD2/a;

.field public final synthetic k:LD2/a;


# direct methods
.method public constructor <init>(LD2/c;LD2/e;LD2/a;LD2/a;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/C;->h:LD2/c;

    iput-object p2, p0, Lr/C;->i:LD2/e;

    iput-object p3, p0, Lr/C;->j:LD2/a;

    iput-object p4, p0, Lr/C;->k:LD2/a;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/h;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lr/C;

    iget-object v3, p0, Lr/C;->j:LD2/a;

    iget-object v4, p0, Lr/C;->k:LD2/a;

    iget-object v1, p0, Lr/C;->h:LD2/c;

    iget-object v2, p0, Lr/C;->i:LD2/e;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lr/C;-><init>(LD2/c;LD2/e;LD2/a;LD2/a;Lu2/d;)V

    iput-object p1, v6, Lr/C;->g:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lo0/A;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/C;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/C;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/C;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, p0, Lr/C;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x3

    const/4 v4, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v2, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lr/C;->e:LE2/t;

    iget-object v2, p0, Lr/C;->g:Ljava/lang/Object;

    check-cast v2, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lr/C;->g:Ljava/lang/Object;

    check-cast v1, Lo0/A;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lr/C;->g:Ljava/lang/Object;

    check-cast p1, Lo0/A;

    iput-object p1, p0, Lr/C;->g:Ljava/lang/Object;

    iput v4, p0, Lr/C;->f:I

    invoke-static {p1, p0, v2}, Lr/V0;->c(Lo0/A;Lw2/h;I)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    return-object v0

    :cond_4
    move-object v11, v1

    move-object v1, p1

    move-object p1, v11

    :goto_0
    check-cast p1, Lo0/s;

    new-instance v10, LE2/t;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    iget-wide v5, p1, Lo0/s;->a:J

    new-instance v8, LD0/a;

    const/4 v4, 0x6

    invoke-direct {v8, v4, v10}, LD0/a;-><init>(ILjava/lang/Object;)V

    iput-object v1, p0, Lr/C;->g:Ljava/lang/Object;

    iput-object v10, p0, Lr/C;->e:LE2/t;

    iput v2, p0, Lr/C;->f:I

    iget v7, p1, Lo0/s;->i:I

    move-object v4, v1

    move-object v9, p0

    invoke-static/range {v4 .. v9}, Lr/F;->b(Lo0/A;JILD0/a;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    move-object v2, v1

    move-object v1, v10

    :goto_1
    check-cast p1, Lo0/s;

    if-eqz p1, :cond_8

    new-instance v4, Lb0/c;

    iget-wide v5, p1, Lo0/s;->c:J

    invoke-direct {v4, v5, v6}, Lb0/c;-><init>(J)V

    iget-object v5, p0, Lr/C;->h:LD2/c;

    invoke-interface {v5, v4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget v1, v1, LE2/t;->d:F

    new-instance v4, Ljava/lang/Float;

    invoke-direct {v4, v1}, Ljava/lang/Float;-><init>(F)V

    iget-object v1, p0, Lr/C;->i:LD2/e;

    invoke-interface {v1, p1, v4}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v4, LA/J;

    const/16 v5, 0x19

    invoke-direct {v4, v5, v1}, LA/J;-><init>(ILjava/lang/Object;)V

    const/4 v1, 0x0

    iput-object v1, p0, Lr/C;->g:Ljava/lang/Object;

    iput-object v1, p0, Lr/C;->e:LE2/t;

    iput v3, p0, Lr/C;->f:I

    iget-wide v5, p1, Lo0/s;->a:J

    invoke-static {v2, v5, v6, v4, p0}, Lr/F;->e(Lo0/A;JLA/J;Lw2/a;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_7

    iget-object p1, p0, Lr/C;->j:LD2/a;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    goto :goto_3

    :cond_7
    iget-object p1, p0, Lr/C;->k:LD2/a;

    invoke-interface {p1}, LD2/a;->a()Ljava/lang/Object;

    :cond_8
    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
