.class public abstract LI/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:J

.field public static final B:J

.field public static final C:J

.field public static final D:LI0/y;

.field public static final E:LI0/A;

.field public static final F:J

.field public static final G:J

.field public static final H:J

.field public static final I:LI0/y;

.field public static final J:LI0/A;

.field public static final K:J

.field public static final L:J

.field public static final M:J

.field public static final N:LI0/y;

.field public static final O:LI0/A;

.field public static final P:J

.field public static final Q:J

.field public static final R:J

.field public static final S:LI0/y;

.field public static final T:LI0/A;

.field public static final U:J

.field public static final V:J

.field public static final W:J

.field public static final X:LI0/y;

.field public static final Y:LI0/A;

.field public static final Z:J

.field public static final a:LI0/A;

.field public static final a0:J

.field public static final b:J

.field public static final b0:J

.field public static final c:J

.field public static final c0:LI0/y;

.field public static final d:J

.field public static final d0:LI0/A;

.field public static final e:LI0/y;

.field public static final e0:J

.field public static final f:LI0/A;

.field public static final f0:J

.field public static final g:J

.field public static final g0:J

.field public static final h:J

.field public static final h0:LI0/y;

.field public static final i:J

.field public static final i0:LI0/A;

.field public static final j:LI0/y;

.field public static final j0:J

.field public static final k:LI0/A;

.field public static final k0:J

.field public static final l:J

.field public static final l0:J

.field public static final m:J

.field public static final m0:LI0/y;

.field public static final n:J

.field public static final n0:LI0/A;

.field public static final o:LI0/y;

.field public static final o0:J

.field public static final p:LI0/A;

.field public static final p0:J

.field public static final q:J

.field public static final q0:J

.field public static final r:J

.field public static final r0:LI0/y;

.field public static final s:J

.field public static final s0:LI0/A;

.field public static final t:LI0/y;

.field public static final t0:J

.field public static final u:LI0/A;

.field public static final u0:J

.field public static final v:J

.field public static final v0:J

.field public static final w:J

.field public static final w0:LI0/y;

.field public static final x:J

.field public static final y:LI0/y;

.field public static final z:LI0/A;


# direct methods
.method static constructor <clinit>()V
    .locals 21

    sget-object v0, LI/j;->a:LI0/y;

    sget-object v0, LI0/l;->e:LI0/A;

    sput-object v0, LI/i;->a:LI0/A;

    const-wide/high16 v1, 0x4038000000000000L    # 24.0

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v3

    sput-wide v3, LI/i;->b:J

    const/16 v3, 0x10

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v4

    sput-wide v4, LI/i;->c:J

    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v6

    sput-wide v6, LI/i;->d:J

    sget-object v6, LI/j;->b:LI0/y;

    sput-object v6, LI/i;->e:LI0/y;

    sput-object v0, LI/i;->f:LI0/A;

    const-wide/high16 v7, 0x4034000000000000L    # 20.0

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v9

    sput-wide v9, LI/i;->g:J

    const/16 v9, 0xe

    invoke-static {v9}, Lp3/l;->M(I)J

    move-result-wide v10

    sput-wide v10, LI/i;->h:J

    const-wide v10, 0x3fc999999999999aL    # 0.2

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v12

    sput-wide v12, LI/i;->i:J

    sput-object v6, LI/i;->j:LI0/y;

    sput-object v0, LI/i;->k:LI0/A;

    const-wide/high16 v12, 0x4030000000000000L    # 16.0

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v14

    sput-wide v14, LI/i;->l:J

    const/16 v14, 0xc

    invoke-static {v14}, Lp3/l;->M(I)J

    move-result-wide v15

    sput-wide v15, LI/i;->m:J

    const-wide v15, 0x3fd999999999999aL    # 0.4

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->n:J

    sput-object v6, LI/i;->o:LI0/y;

    sput-object v0, LI/i;->p:LI0/A;

    const-wide/high16 v15, 0x4050000000000000L    # 64.0

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->q:J

    const/16 v15, 0x39

    invoke-static {v15}, Lp3/l;->M(I)J

    move-result-wide v15

    sput-wide v15, LI/i;->r:J

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v15

    invoke-static/range {v15 .. v16}, Lp3/l;->v(J)V

    const-wide v17, 0xff00000000L

    and-long v10, v15, v17

    invoke-static/range {v15 .. v16}, LP0/m;->c(J)F

    move-result v15

    neg-float v15, v15

    invoke-static {v15, v10, v11}, Lp3/l;->W(FJ)J

    move-result-wide v10

    sput-wide v10, LI/i;->s:J

    sput-object v6, LI/i;->t:LI0/y;

    sput-object v0, LI/i;->u:LI0/A;

    const-wide/high16 v10, 0x404a000000000000L    # 52.0

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v10

    sput-wide v10, LI/i;->v:J

    const/16 v10, 0x2d

    invoke-static {v10}, Lp3/l;->M(I)J

    move-result-wide v10

    sput-wide v10, LI/i;->w:J

    const-wide/16 v10, 0x0

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->x:J

    sput-object v6, LI/i;->y:LI0/y;

    sput-object v0, LI/i;->z:LI0/A;

    const-wide/high16 v15, 0x4046000000000000L    # 44.0

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->A:J

    const/16 v15, 0x24

    invoke-static {v15}, Lp3/l;->M(I)J

    move-result-wide v15

    sput-wide v15, LI/i;->B:J

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->C:J

    sput-object v6, LI/i;->D:LI0/y;

    sput-object v0, LI/i;->E:LI0/A;

    const-wide/high16 v15, 0x4044000000000000L    # 40.0

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->F:J

    const/16 v15, 0x20

    invoke-static {v15}, Lp3/l;->M(I)J

    move-result-wide v15

    sput-wide v15, LI/i;->G:J

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->H:J

    sput-object v6, LI/i;->I:LI0/y;

    sput-object v0, LI/i;->J:LI0/A;

    const-wide/high16 v15, 0x4042000000000000L    # 36.0

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->K:J

    const/16 v15, 0x1c

    invoke-static {v15}, Lp3/l;->M(I)J

    move-result-wide v15

    sput-wide v15, LI/i;->L:J

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->M:J

    sput-object v6, LI/i;->N:LI0/y;

    sput-object v0, LI/i;->O:LI0/A;

    const-wide/high16 v15, 0x4040000000000000L    # 32.0

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->P:J

    const/16 v15, 0x18

    invoke-static {v15}, Lp3/l;->M(I)J

    move-result-wide v15

    sput-wide v15, LI/i;->Q:J

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->R:J

    sput-object v6, LI/i;->S:LI0/y;

    sput-object v0, LI/i;->T:LI0/A;

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v15

    sput-wide v15, LI/i;->U:J

    invoke-static {v9}, Lp3/l;->M(I)J

    move-result-wide v15

    sput-wide v15, LI/i;->V:J

    const-wide v15, 0x3fb999999999999aL    # 0.1

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v17

    sput-wide v17, LI/i;->W:J

    sget-object v17, LI/j;->a:LI0/y;

    sput-object v17, LI/i;->X:LI0/y;

    sput-object v0, LI/i;->Y:LI0/A;

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v19

    sput-wide v19, LI/i;->Z:J

    invoke-static {v14}, Lp3/l;->M(I)J

    move-result-wide v19

    sput-wide v19, LI/i;->a0:J

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v19

    sput-wide v19, LI/i;->b0:J

    sput-object v17, LI/i;->c0:LI0/y;

    sput-object v0, LI/i;->d0:LI0/A;

    invoke-static {v12, v13}, Lp3/l;->L(D)J

    move-result-wide v12

    sput-wide v12, LI/i;->e0:J

    const/16 v12, 0xb

    invoke-static {v12}, Lp3/l;->M(I)J

    move-result-wide v12

    sput-wide v12, LI/i;->f0:J

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v4

    sput-wide v4, LI/i;->g0:J

    sput-object v17, LI/i;->h0:LI0/y;

    sput-object v0, LI/i;->i0:LI0/A;

    const-wide/high16 v4, 0x403c000000000000L    # 28.0

    invoke-static {v4, v5}, Lp3/l;->L(D)J

    move-result-wide v4

    sput-wide v4, LI/i;->j0:J

    const/16 v4, 0x16

    invoke-static {v4}, Lp3/l;->M(I)J

    move-result-wide v4

    sput-wide v4, LI/i;->k0:J

    invoke-static {v10, v11}, Lp3/l;->L(D)J

    move-result-wide v4

    sput-wide v4, LI/i;->l0:J

    sput-object v6, LI/i;->m0:LI0/y;

    sput-object v0, LI/i;->n0:LI0/A;

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v1

    sput-wide v1, LI/i;->o0:J

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v1

    sput-wide v1, LI/i;->p0:J

    const-wide v1, 0x3fc999999999999aL    # 0.2

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v1

    sput-wide v1, LI/i;->q0:J

    sput-object v17, LI/i;->r0:LI0/y;

    sput-object v0, LI/i;->s0:LI0/A;

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v0

    sput-wide v0, LI/i;->t0:J

    invoke-static {v9}, Lp3/l;->M(I)J

    move-result-wide v0

    sput-wide v0, LI/i;->u0:J

    invoke-static/range {v15 .. v16}, Lp3/l;->L(D)J

    move-result-wide v0

    sput-wide v0, LI/i;->v0:J

    sput-object v17, LI/i;->w0:LI0/y;

    return-void
.end method
