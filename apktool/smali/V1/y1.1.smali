.class public final LV1/y1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LW1/b;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LW1/a;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LJ/c0;


# direct methods
.method public constructor <init>(LW1/b;Ljava/lang/String;LW1/a;Ljava/lang/String;LJ/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/y1;->d:LW1/b;

    iput-object p2, p0, LV1/y1;->e:Ljava/lang/String;

    iput-object p3, p0, LV1/y1;->f:LW1/a;

    iput-object p4, p0, LV1/y1;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/y1;->h:LJ/c0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v22, p1

    check-cast v22, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    invoke-virtual/range {v22 .. v22}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual/range {v22 .. v22}, LJ/p;->Q()V

    goto :goto_3

    :cond_1
    :goto_0
    iget-object v3, v0, LV1/y1;->d:LW1/b;

    sget-object v1, LV1/B1;->a:Ljava/util/List;

    iget-object v1, v0, LV1/y1;->h:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, v0, LV1/y1;->e:Ljava/lang/String;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v2, v0, LV1/y1;->f:LW1/a;

    if-eqz v1, :cond_2

    iget-wide v1, v2, LW1/a;->h:J

    :goto_1
    move-wide/from16 v26, v1

    goto :goto_2

    :cond_2
    iget-wide v1, v2, LW1/a;->b:J

    goto :goto_1

    :goto_2
    const/16 v24, 0x0

    const v25, 0xfffa

    iget-object v1, v0, LV1/y1;->g:Ljava/lang/String;

    const/4 v2, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    iget-object v3, v3, LW1/b;->k:LD0/J;

    move-object/from16 v21, v3

    const/16 v23, 0x0

    move-wide/from16 v3, v26

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
