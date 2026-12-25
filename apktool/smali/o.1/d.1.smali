.class public final Lo/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lo/n0;

.field public final b:Ljava/lang/Object;

.field public final c:Lo/m;

.field public final d:LJ/j0;

.field public final e:LJ/j0;

.field public final f:Lo/P;

.field public final g:Lo/r;

.field public final h:Lo/r;

.field public final i:Lo/r;

.field public final j:Lo/r;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lo/n0;Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lo/d;->a:Lo/n0;

    .line 3
    iput-object p3, p0, Lo/d;->b:Ljava/lang/Object;

    .line 4
    new-instance v0, Lo/m;

    const/16 v1, 0x3c

    const/4 v2, 0x0

    invoke-direct {v0, p2, p1, v2, v1}, Lo/m;-><init>(Lo/n0;Ljava/lang/Object;Lo/r;I)V

    iput-object v0, p0, Lo/d;->c:Lo/m;

    .line 5
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    sget-object v1, LJ/W;->i:LJ/W;

    .line 7
    invoke-static {p2, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    .line 8
    iput-object p2, p0, Lo/d;->d:LJ/j0;

    .line 9
    invoke-static {p1, v1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    .line 10
    iput-object p1, p0, Lo/d;->e:LJ/j0;

    .line 11
    new-instance p1, Lo/P;

    invoke-direct {p1}, Lo/P;-><init>()V

    iput-object p1, p0, Lo/d;->f:Lo/P;

    .line 12
    new-instance p1, Lo/S;

    invoke-direct {p1, p3}, Lo/S;-><init>(Ljava/lang/Object;)V

    .line 13
    iget-object p1, v0, Lo/m;->f:Lo/r;

    .line 14
    instance-of p2, p1, Lo/n;

    if-eqz p2, :cond_0

    sget-object p3, Lo/e;->e:Lo/n;

    goto :goto_0

    .line 15
    :cond_0
    instance-of p3, p1, Lo/o;

    if-eqz p3, :cond_1

    sget-object p3, Lo/e;->f:Lo/o;

    goto :goto_0

    .line 16
    :cond_1
    instance-of p3, p1, Lo/p;

    if-eqz p3, :cond_2

    sget-object p3, Lo/e;->g:Lo/p;

    goto :goto_0

    .line 17
    :cond_2
    sget-object p3, Lo/e;->h:Lo/q;

    .line 18
    :goto_0
    iput-object p3, p0, Lo/d;->g:Lo/r;

    if-eqz p2, :cond_3

    .line 19
    sget-object p1, Lo/e;->a:Lo/n;

    goto :goto_1

    .line 20
    :cond_3
    instance-of p2, p1, Lo/o;

    if-eqz p2, :cond_4

    sget-object p1, Lo/e;->b:Lo/o;

    goto :goto_1

    .line 21
    :cond_4
    instance-of p1, p1, Lo/p;

    if-eqz p1, :cond_5

    sget-object p1, Lo/e;->c:Lo/p;

    goto :goto_1

    .line 22
    :cond_5
    sget-object p1, Lo/e;->d:Lo/q;

    .line 23
    :goto_1
    iput-object p1, p0, Lo/d;->h:Lo/r;

    .line 24
    iput-object p3, p0, Lo/d;->i:Lo/r;

    .line 25
    iput-object p1, p0, Lo/d;->j:Lo/r;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lo/n0;Ljava/lang/Object;I)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 26
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lo/d;-><init>(Ljava/lang/Object;Lo/n0;Ljava/lang/Object;)V

    return-void
.end method

.method public static final a(Lo/d;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Lo/d;->g:Lo/r;

    iget-object v1, p0, Lo/d;->i:Lo/r;

    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v2, p0, Lo/d;->j:Lo/r;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lo/d;->h:Lo/r;

    invoke-static {v2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object p0, p0, Lo/d;->a:Lo/n0;

    iget-object v0, p0, Lo/n0;->a:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo/r;

    invoke-virtual {v0}, Lo/r;->b()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v4, v3, :cond_3

    invoke-virtual {v0, v4}, Lo/r;->a(I)F

    move-result v6

    invoke-virtual {v1, v4}, Lo/r;->a(I)F

    move-result v7

    cmpg-float v6, v6, v7

    if-ltz v6, :cond_1

    invoke-virtual {v0, v4}, Lo/r;->a(I)F

    move-result v6

    invoke-virtual {v2, v4}, Lo/r;->a(I)F

    move-result v7

    cmpl-float v6, v6, v7

    if-lez v6, :cond_2

    :cond_1
    invoke-virtual {v0, v4}, Lo/r;->a(I)F

    move-result v5

    invoke-virtual {v1, v4}, Lo/r;->a(I)F

    move-result v6

    invoke-virtual {v2, v4}, Lo/r;->a(I)F

    move-result v7

    invoke-static {v5, v6, v7}, LE1/b;->B(FFF)F

    move-result v5

    invoke-virtual {v0, v5, v4}, Lo/r;->e(FI)V

    const/4 v5, 0x1

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    if-eqz v5, :cond_4

    iget-object p0, p0, Lo/n0;->b:LD2/c;

    invoke-interface {p0, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :cond_4
    :goto_1
    return-object p1
.end method

.method public static final b(Lo/d;)V
    .locals 3

    iget-object v0, p0, Lo/d;->c:Lo/m;

    iget-object v1, v0, Lo/m;->f:Lo/r;

    invoke-virtual {v1}, Lo/r;->d()V

    const-wide/high16 v1, -0x8000000000000000L

    iput-wide v1, v0, Lo/m;->g:J

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object p0, p0, Lo/d;->d:LJ/j0;

    invoke-virtual {p0, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public static c(Lo/d;Ljava/lang/Object;Lo/l;LD2/c;Lu2/d;I)Ljava/lang/Object;
    .locals 15

    move-object v8, p0

    iget-object v0, v8, Lo/d;->a:Lo/n0;

    iget-object v0, v0, Lo/n0;->b:LD2/c;

    iget-object v1, v8, Lo/d;->c:Lo/m;

    iget-object v1, v1, Lo/m;->f:Lo/r;

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v6, v0

    goto :goto_0

    :cond_0
    move-object/from16 v6, p3

    :goto_0
    invoke-virtual {p0}, Lo/d;->d()Ljava/lang/Object;

    move-result-object v12

    new-instance v3, Lo/Z;

    iget-object v11, v8, Lo/d;->a:Lo/n0;

    iget-object v0, v11, Lo/n0;->a:LD2/c;

    invoke-interface {v0, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    check-cast v14, Lo/r;

    move-object v9, v3

    move-object/from16 v10, p2

    move-object/from16 v13, p1

    invoke-direct/range {v9 .. v14}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    iget-object v0, v8, Lo/d;->c:Lo/m;

    iget-wide v4, v0, Lo/m;->g:J

    new-instance v9, Lo/b;

    const/4 v7, 0x0

    move-object v0, v9

    move-object v1, p0

    invoke-direct/range {v0 .. v7}, Lo/b;-><init>(Lo/d;Ljava/lang/Object;Lo/Z;JLD2/c;Lu2/d;)V

    iget-object v0, v8, Lo/d;->f:Lo/P;

    move-object/from16 v1, p4

    invoke-static {v0, v9, v1}, Lo/P;->a(Lo/P;LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo/d;->c:Lo/m;

    iget-object v0, v0, Lo/m;->e:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final e(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lo/c;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lo/c;-><init>(Lo/d;Ljava/lang/Object;Lu2/d;)V

    iget-object p1, p0, Lo/d;->f:Lo/P;

    invoke-static {p1, v0, p2}, Lo/P;->a(Lo/P;LD2/c;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
