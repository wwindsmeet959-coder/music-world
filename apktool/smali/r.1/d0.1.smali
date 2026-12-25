.class public final Lr/d0;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public d:I

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lr/w0;

.field public final synthetic g:J

.field public final synthetic h:LE2/t;


# direct methods
.method public constructor <init>(Lr/w0;JLE2/t;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lr/d0;->f:Lr/w0;

    iput-wide p2, p0, Lr/d0;->g:J

    iput-object p4, p0, Lr/d0;->h:LE2/t;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 7

    new-instance v6, Lr/d0;

    iget-wide v2, p0, Lr/d0;->g:J

    iget-object v4, p0, Lr/d0;->h:LE2/t;

    iget-object v1, p0, Lr/d0;->f:Lr/w0;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lr/d0;-><init>(Lr/w0;JLE2/t;Lu2/d;)V

    iput-object p1, v6, Lr/d0;->e:Ljava/lang/Object;

    return-object v6
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lr/t0;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lr/d0;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lr/d0;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lr/d0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    move-object v6, p0

    sget-object v7, Lv2/a;->d:Lv2/a;

    iget v0, v6, Lr/d0;->d:I

    sget-object v8, Lq2/y;->a:Lq2/y;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-ne v0, v1, :cond_0

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v0, v6, Lr/d0;->e:Ljava/lang/Object;

    check-cast v0, Lr/t0;

    iget-object v2, v6, Lr/d0;->f:Lr/w0;

    iget-wide v3, v6, Lr/d0;->g:J

    invoke-virtual {v2, v3, v4}, Lr/w0;->f(J)F

    move-result v3

    new-instance v4, LG/u;

    iget-object v5, v6, Lr/d0;->h:LE2/t;

    const/4 v9, 0x3

    invoke-direct {v4, v5, v2, v0, v9}, LG/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput v1, v6, Lr/d0;->d:I

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x7

    invoke-static {v0, v0, v1, v2}, Lo/e;->l(FFLjava/lang/Object;I)Lo/S;

    move-result-object v10

    sget-object v1, Lo/o0;->a:Lo/n0;

    new-instance v2, Ljava/lang/Float;

    invoke-direct {v2, v0}, Ljava/lang/Float;-><init>(F)V

    new-instance v13, Ljava/lang/Float;

    invoke-direct {v13, v3}, Ljava/lang/Float;-><init>(F)V

    new-instance v3, Ljava/lang/Float;

    invoke-direct {v3, v0}, Ljava/lang/Float;-><init>(F)V

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v0

    new-instance v3, Lo/n;

    invoke-direct {v3, v0}, Lo/n;-><init>(F)V

    new-instance v5, Lo/Z;

    move-object v9, v5

    move-object v11, v1

    move-object v12, v2

    move-object v14, v3

    invoke-direct/range {v9 .. v14}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    new-instance v0, Lo/m;

    const/16 v9, 0x38

    invoke-direct {v0, v1, v2, v3, v9}, Lo/m;-><init>(Lo/n0;Ljava/lang/Object;Lo/r;I)V

    new-instance v9, LA/J;

    invoke-direct {v9, v4}, LA/J;-><init>(LG/u;)V

    const-wide/high16 v2, -0x8000000000000000L

    move-object v1, v5

    move-object v4, v9

    move-object v5, p0

    invoke-static/range {v0 .. v5}, Lo/e;->c(Lo/m;Lo/i;JLD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v7, :cond_2

    goto :goto_0

    :cond_2
    move-object v0, v8

    :goto_0
    if-ne v0, v7, :cond_3

    goto :goto_1

    :cond_3
    move-object v0, v8

    :goto_1
    if-ne v0, v7, :cond_4

    return-object v7

    :cond_4
    :goto_2
    return-object v8
.end method
