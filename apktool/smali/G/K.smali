.class public final LG/K;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LV/q;

.field public final synthetic g:J

.field public final synthetic h:J

.field public final synthetic i:LI0/s;

.field public final synthetic j:LI0/y;

.field public final synthetic k:LI0/l;

.field public final synthetic l:J

.field public final synthetic m:LO0/h;

.field public final synthetic n:LO0/g;

.field public final synthetic o:J

.field public final synthetic p:I

.field public final synthetic q:Z

.field public final synthetic r:I

.field public final synthetic s:I

.field public final synthetic t:LD2/c;

.field public final synthetic u:LD0/J;

.field public final synthetic v:I

.field public final synthetic w:I

.field public final synthetic x:I


# direct methods
.method public constructor <init>(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;III)V
    .locals 3

    move-object v0, p0

    move-object v1, p1

    iput-object v1, v0, LG/K;->e:Ljava/lang/String;

    move-object v1, p2

    iput-object v1, v0, LG/K;->f:LV/q;

    move-wide v1, p3

    iput-wide v1, v0, LG/K;->g:J

    move-wide v1, p5

    iput-wide v1, v0, LG/K;->h:J

    move-object v1, p7

    iput-object v1, v0, LG/K;->i:LI0/s;

    move-object v1, p8

    iput-object v1, v0, LG/K;->j:LI0/y;

    move-object v1, p9

    iput-object v1, v0, LG/K;->k:LI0/l;

    move-wide v1, p10

    iput-wide v1, v0, LG/K;->l:J

    move-object v1, p12

    iput-object v1, v0, LG/K;->m:LO0/h;

    move-object/from16 v1, p13

    iput-object v1, v0, LG/K;->n:LO0/g;

    move-wide/from16 v1, p14

    iput-wide v1, v0, LG/K;->o:J

    move/from16 v1, p16

    iput v1, v0, LG/K;->p:I

    move/from16 v1, p17

    iput-boolean v1, v0, LG/K;->q:Z

    move/from16 v1, p18

    iput v1, v0, LG/K;->r:I

    move/from16 v1, p19

    iput v1, v0, LG/K;->s:I

    move-object/from16 v1, p20

    iput-object v1, v0, LG/K;->t:LD2/c;

    move-object/from16 v1, p21

    iput-object v1, v0, LG/K;->u:LD0/J;

    move/from16 v1, p22

    iput v1, v0, LG/K;->v:I

    move/from16 v1, p23

    iput v1, v0, LG/K;->w:I

    move/from16 v1, p24

    iput v1, v0, LG/K;->x:I

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v22, p1

    check-cast v22, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, LG/K;->v:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v23

    iget v1, v0, LG/K;->w:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v24

    iget v1, v0, LG/K;->s:I

    move/from16 v19, v1

    iget v1, v0, LG/K;->x:I

    move/from16 v25, v1

    iget-object v1, v0, LG/K;->e:Ljava/lang/String;

    iget-object v2, v0, LG/K;->f:LV/q;

    iget-wide v3, v0, LG/K;->g:J

    iget-wide v5, v0, LG/K;->h:J

    iget-object v7, v0, LG/K;->i:LI0/s;

    iget-object v8, v0, LG/K;->j:LI0/y;

    iget-object v9, v0, LG/K;->k:LI0/l;

    iget-wide v10, v0, LG/K;->l:J

    iget-object v12, v0, LG/K;->m:LO0/h;

    iget-object v13, v0, LG/K;->n:LO0/g;

    iget-wide v14, v0, LG/K;->o:J

    move-object/from16 p1, v1

    iget v1, v0, LG/K;->p:I

    move/from16 v16, v1

    iget-boolean v1, v0, LG/K;->q:Z

    move/from16 v17, v1

    iget v1, v0, LG/K;->r:I

    move/from16 v18, v1

    iget-object v1, v0, LG/K;->t:LD2/c;

    move-object/from16 v20, v1

    iget-object v1, v0, LG/K;->u:LD0/J;

    move-object/from16 v21, v1

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v25}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
