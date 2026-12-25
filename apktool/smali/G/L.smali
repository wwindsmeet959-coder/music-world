.class public final LG/L;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LD0/g;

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

.field public final synthetic t:Ljava/util/Map;

.field public final synthetic u:LD2/c;

.field public final synthetic v:LD0/J;

.field public final synthetic w:I

.field public final synthetic x:I


# direct methods
.method public constructor <init>(LD0/g;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILjava/util/Map;LD2/c;LD0/J;II)V
    .locals 3

    move-object v0, p0

    move-object v1, p1

    iput-object v1, v0, LG/L;->e:LD0/g;

    move-object v1, p2

    iput-object v1, v0, LG/L;->f:LV/q;

    move-wide v1, p3

    iput-wide v1, v0, LG/L;->g:J

    move-wide v1, p5

    iput-wide v1, v0, LG/L;->h:J

    move-object v1, p7

    iput-object v1, v0, LG/L;->i:LI0/s;

    move-object v1, p8

    iput-object v1, v0, LG/L;->j:LI0/y;

    move-object v1, p9

    iput-object v1, v0, LG/L;->k:LI0/l;

    move-wide v1, p10

    iput-wide v1, v0, LG/L;->l:J

    move-object v1, p12

    iput-object v1, v0, LG/L;->m:LO0/h;

    move-object/from16 v1, p13

    iput-object v1, v0, LG/L;->n:LO0/g;

    move-wide/from16 v1, p14

    iput-wide v1, v0, LG/L;->o:J

    move/from16 v1, p16

    iput v1, v0, LG/L;->p:I

    move/from16 v1, p17

    iput-boolean v1, v0, LG/L;->q:Z

    move/from16 v1, p18

    iput v1, v0, LG/L;->r:I

    move/from16 v1, p19

    iput v1, v0, LG/L;->s:I

    move-object/from16 v1, p20

    iput-object v1, v0, LG/L;->t:Ljava/util/Map;

    move-object/from16 v1, p21

    iput-object v1, v0, LG/L;->u:LD2/c;

    move-object/from16 v1, p22

    iput-object v1, v0, LG/L;->v:LD0/J;

    move/from16 v1, p23

    iput v1, v0, LG/L;->w:I

    move/from16 v1, p24

    iput v1, v0, LG/L;->x:I

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v23, p1

    check-cast v23, LJ/p;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, LG/L;->w:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v24

    iget v1, v0, LG/L;->x:I

    invoke-static {v1}, LJ/d;->Z(I)I

    move-result v25

    iget-object v1, v0, LG/L;->e:LD0/g;

    iget v2, v0, LG/L;->s:I

    move/from16 v19, v2

    iget-object v2, v0, LG/L;->t:Ljava/util/Map;

    move-object/from16 v20, v2

    iget-object v2, v0, LG/L;->f:LV/q;

    iget-wide v3, v0, LG/L;->g:J

    iget-wide v5, v0, LG/L;->h:J

    iget-object v7, v0, LG/L;->i:LI0/s;

    iget-object v8, v0, LG/L;->j:LI0/y;

    iget-object v9, v0, LG/L;->k:LI0/l;

    iget-wide v10, v0, LG/L;->l:J

    iget-object v12, v0, LG/L;->m:LO0/h;

    iget-object v13, v0, LG/L;->n:LO0/g;

    iget-wide v14, v0, LG/L;->o:J

    move-object/from16 p1, v1

    iget v1, v0, LG/L;->p:I

    move/from16 v16, v1

    iget-boolean v1, v0, LG/L;->q:Z

    move/from16 v17, v1

    iget v1, v0, LG/L;->r:I

    move/from16 v18, v1

    iget-object v1, v0, LG/L;->u:LD2/c;

    move-object/from16 v21, v1

    iget-object v1, v0, LG/L;->v:LD0/J;

    move-object/from16 v22, v1

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v25}, LG/M;->c(LD0/g;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILjava/util/Map;LD2/c;LD0/J;LJ/p;II)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1
.end method
