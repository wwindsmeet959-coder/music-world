.class public abstract Lp3/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static b:Li0/f;

.field public static c:Li0/f;

.field public static d:Li0/f;

.field public static e:Li0/f;

.field public static f:Li0/f;

.field public static g:Li0/f;

.field public static h:Li0/f;

.field public static i:Li0/f;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    const/16 v0, 0x1c

    iput v0, p0, Lp3/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final A()Li0/f;
    .locals 12

    sget-object v0, Lp3/d;->b:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Delete"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const/high16 v2, 0x40c00000    # 6.0f

    const/high16 v3, 0x41980000    # 19.0f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v3

    const v7, 0x3f666666    # 0.9f

    const/high16 v8, 0x40000000    # 2.0f

    const/4 v5, 0x0

    const v6, 0x3f8ccccd    # 1.1f

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x40000000    # 2.0f

    move-object v4, v3

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v11, 0x41000000    # 8.0f

    invoke-virtual {v3, v11}, LE2/z;->j(F)V

    const/high16 v7, 0x40000000    # 2.0f

    const v8, -0x4099999a    # -0.9f

    const v5, 0x3f8ccccd    # 1.1f

    const/4 v6, 0x0

    const/high16 v10, -0x40000000    # -2.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x41100000    # 9.0f

    invoke-virtual {v3, v4}, LE2/z;->q(F)V

    const v7, -0x4099999a    # -0.9f

    const/high16 v8, -0x40000000    # -2.0f

    const/4 v5, 0x0

    const v6, -0x40733333    # -1.1f

    const/high16 v9, -0x40000000    # -2.0f

    move-object v4, v3

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v3, v11}, LE2/z;->i(F)V

    const/high16 v7, -0x40000000    # -2.0f

    const v8, 0x3f666666    # 0.9f

    const v5, -0x40733333    # -1.1f

    const/4 v6, 0x0

    const/high16 v10, 0x40000000    # 2.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x41200000    # 10.0f

    invoke-virtual {v3, v4}, LE2/z;->r(F)V

    invoke-virtual {v3}, LE2/z;->f()V

    const/high16 v4, 0x41900000    # 18.0f

    const/high16 v11, 0x40800000    # 4.0f

    invoke-virtual {v3, v4, v11}, LE2/z;->m(FF)V

    const/high16 v4, -0x3fe00000    # -2.5f

    invoke-virtual {v3, v4}, LE2/z;->j(F)V

    const v4, -0x40ca3d71    # -0.71f

    invoke-virtual {v3, v4, v4}, LE2/z;->l(FF)V

    const v7, -0x411eb852    # -0.44f

    const v8, -0x416b851f    # -0.29f

    const v5, -0x41c7ae14    # -0.18f

    const v6, -0x41c7ae14    # -0.18f

    const v9, -0x40cccccd    # -0.7f

    const v10, -0x416b851f    # -0.29f

    move-object v4, v3

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x411e8f5c    # 9.91f

    invoke-virtual {v3, v4}, LE2/z;->i(F)V

    const v7, -0x40fae148    # -0.52f

    const v8, 0x3de147ae    # 0.11f

    const v5, -0x417ae148    # -0.26f

    const/4 v6, 0x0

    const v10, 0x3e947ae1    # 0.29f

    move-object v4, v3

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x41080000    # 8.5f

    invoke-virtual {v3, v4, v11}, LE2/z;->k(FF)V

    invoke-virtual {v3, v2}, LE2/z;->i(F)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, 0x3ee66666    # 0.45f

    const v5, -0x40f33333    # -0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v3

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v2, 0x3ee66666    # 0.45f

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v3, v2, v4, v4, v4}, LE2/z;->o(FFFF)V

    const/high16 v2, 0x41400000    # 12.0f

    invoke-virtual {v3, v2}, LE2/z;->j(F)V

    const/high16 v7, 0x3f800000    # 1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, 0x3f0ccccd    # 0.55f

    const/high16 v9, 0x3f800000    # 1.0f

    const/high16 v10, -0x40800000    # -1.0f

    move-object v4, v3

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v2, -0x4119999a    # -0.45f

    const/high16 v4, -0x40800000    # -1.0f

    invoke-virtual {v3, v2, v4, v4, v4}, LE2/z;->o(FFFF)V

    invoke-virtual {v3}, LE2/z;->f()V

    iget-object v2, v3, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/d;->b:Li0/f;

    return-object v0
.end method

.method public static final B()Li0/f;
    .locals 14

    const v0, 0x3dcccccd    # 0.1f

    const v1, -0x42333333    # -0.1f

    sget-object v2, Lp3/d;->c:Li0/f;

    if-eqz v2, :cond_0

    return-object v2

    :cond_0
    new-instance v2, Li0/e;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-string v4, "Rounded.FavoriteBorder"

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const/high16 v7, 0x41c00000    # 24.0f

    const/high16 v8, 0x41c00000    # 24.0f

    const-wide/16 v9, 0x0

    const/16 v13, 0x60

    move-object v3, v2

    invoke-direct/range {v3 .. v13}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v3, Li0/G;->a:I

    new-instance v3, Lc0/S;

    sget-wide v4, Lc0/u;->b:J

    invoke-direct {v3, v4, v5}, Lc0/S;-><init>(J)V

    const v4, 0x419d47ae    # 19.66f

    const v5, 0x407f5c29    # 3.99f

    invoke-static {v4, v5}, LB/j;->d(FF)LE2/z;

    move-result-object v4

    const v9, -0x3f433333    # -5.9f

    const v10, -0x408a3d71    # -0.96f

    const v11, -0x3f0ae148    # -7.66f

    const v12, 0x3f8ccccd    # 1.1f

    const v7, -0x3fd70a3d    # -2.64f

    const v8, -0x4019999a    # -1.8f

    move-object v6, v4

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x3f5f5c29    # -5.02f

    const v10, -0x3fc5c28f    # -2.91f

    const v12, -0x40733333    # -1.1f

    const v7, -0x401eb852    # -1.76f

    const v8, -0x3ffc28f6    # -2.06f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x3fee147b    # -2.28f

    const v10, 0x40251eb8    # 2.58f

    const v11, -0x3fea3d71    # -2.34f

    const v12, 0x408947ae    # 4.29f

    const v7, -0x404ccccd    # -1.4f

    const v8, 0x3f75c28f    # 0.96f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x40533333    # 3.3f

    const v10, 0x40dfae14    # 6.99f

    const v11, 0x4108cccd    # 8.55f

    const v12, 0x413c28f6    # 11.76f

    const v7, -0x41f0a3d7    # -0.14f

    const v8, 0x407851ec    # 3.88f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v5, 0x3db851ec    # 0.09f

    invoke-virtual {v4, v0, v5}, LE2/z;->l(FF)V

    const v9, 0x3ff70a3d    # 1.93f

    const v10, 0x3f30a3d7    # 0.69f

    const v11, 0x402c28f6    # 2.69f

    const v12, -0x43dc28f6    # -0.01f

    const v7, 0x3f428f5c    # 0.76f

    const v8, 0x3f30a3d7    # 0.69f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v5, 0x3de147ae    # 0.11f

    invoke-virtual {v4, v5, v1}, LE2/z;->l(FF)V

    const v9, 0x410ae148    # 8.68f

    const v10, -0x3f0428f6    # -7.87f

    const v11, 0x4108cccd    # 8.55f

    const/high16 v12, -0x3ec40000    # -11.75f

    const/high16 v7, 0x40a80000    # 5.25f

    const v8, -0x3f67ae14    # -4.76f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x408f5c29    # -0.94f

    const v10, -0x3fab851f    # -3.32f

    const v11, -0x3fea3d71    # -2.34f

    const v12, -0x3f770a3d    # -4.28f

    const v7, -0x428a3d71    # -0.06f

    const v8, -0x40266666    # -1.7f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v4}, LE2/z;->f()V

    const v5, 0x4141999a    # 12.1f

    const v6, 0x41946666    # 18.55f

    invoke-virtual {v4, v5, v6}, LE2/z;->m(FF)V

    invoke-virtual {v4, v1, v0}, LE2/z;->l(FF)V

    invoke-virtual {v4, v1, v1}, LE2/z;->l(FF)V

    const/high16 v9, 0x40800000    # 4.0f

    const v10, 0x41363d71    # 11.39f

    const/high16 v11, 0x40800000    # 4.0f

    const/high16 v12, 0x41080000    # 8.5f

    const v7, 0x40e47ae1    # 7.14f

    const v8, 0x4163d70a    # 14.24f

    move-object v6, v4

    invoke-virtual/range {v6 .. v12}, LE2/z;->g(FFFFFF)V

    const/high16 v9, 0x40b00000    # 5.5f

    const/high16 v10, 0x40a00000    # 5.0f

    const/high16 v11, 0x40f00000    # 7.5f

    const/high16 v12, 0x40a00000    # 5.0f

    const/high16 v7, 0x40800000    # 4.0f

    const/high16 v8, 0x40d00000    # 6.5f

    invoke-virtual/range {v6 .. v12}, LE2/z;->g(FFFFFF)V

    const v9, 0x40428f5c    # 3.04f

    const v10, 0x3f7d70a4    # 0.99f

    const v11, 0x40647ae1    # 3.57f

    const v12, 0x40170a3d    # 2.36f

    const v7, 0x3fc51eb8    # 1.54f

    const/4 v8, 0x0

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v0, 0x3fef5c29    # 1.87f

    invoke-virtual {v4, v0}, LE2/z;->j(F)V

    const v9, 0x416f5c29    # 14.96f

    const/high16 v10, 0x40a00000    # 5.0f

    const/high16 v11, 0x41840000    # 16.5f

    const/high16 v12, 0x40a00000    # 5.0f

    const v7, 0x41575c29    # 13.46f

    const v8, 0x40bfae14    # 5.99f

    invoke-virtual/range {v6 .. v12}, LE2/z;->g(FFFFFF)V

    const/high16 v9, 0x40600000    # 3.5f

    const/high16 v10, 0x3fc00000    # 1.5f

    const/high16 v11, 0x40600000    # 3.5f

    const/high16 v12, 0x40600000    # 3.5f

    const/high16 v7, 0x40000000    # 2.0f

    const/4 v8, 0x0

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x3fb70a3d    # -3.14f

    const v10, 0x40b7ae14    # 5.74f

    const v11, -0x3f033333    # -7.9f

    const v12, 0x4120cccd    # 10.05f

    const/4 v7, 0x0

    const v8, 0x4038f5c3    # 2.89f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v4}, LE2/z;->f()V

    iget-object v0, v4, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v0, v3}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/d;->c:Li0/f;

    return-object v0
.end method

.method public static final C()Li0/f;
    .locals 12

    sget-object v0, Lp3/d;->d:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Info"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const/high16 v2, 0x41400000    # 12.0f

    const/high16 v3, 0x40000000    # 2.0f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v11

    const/high16 v7, 0x40000000    # 2.0f

    const v8, 0x40cf5c29    # 6.48f

    const v5, 0x40cf5c29    # 6.48f

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x41400000    # 12.0f

    move-object v4, v11

    invoke-virtual/range {v4 .. v10}, LE2/z;->g(FFFFFF)V

    const v4, 0x408f5c29    # 4.48f

    const/high16 v5, 0x41200000    # 10.0f

    invoke-virtual {v11, v4, v5, v5, v5}, LE2/z;->o(FFFF)V

    const v4, -0x3f70a3d7    # -4.48f

    const/high16 v6, -0x3ee00000    # -10.0f

    invoke-virtual {v11, v5, v4, v5, v6}, LE2/z;->o(FFFF)V

    const v4, 0x418c28f6    # 17.52f

    invoke-virtual {v11, v4, v3, v2, v3}, LE2/z;->n(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v4, 0x41880000    # 17.0f

    invoke-virtual {v11, v2, v4}, LE2/z;->m(FF)V

    const/high16 v7, -0x40800000    # -1.0f

    const v8, -0x4119999a    # -0.45f

    const v5, -0x40f33333    # -0.55f

    const/4 v6, 0x0

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, -0x40800000    # -1.0f

    move-object v4, v11

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v2, -0x3f800000    # -4.0f

    invoke-virtual {v11, v2}, LE2/z;->r(F)V

    const v7, 0x3ee66666    # 0.45f

    const/high16 v8, -0x40800000    # -1.0f

    const/4 v5, 0x0

    const v6, -0x40f33333    # -0.55f

    const/high16 v9, 0x3f800000    # 1.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v2, 0x3ee66666    # 0.45f

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v11, v4, v2, v4, v4}, LE2/z;->o(FFFF)V

    const/high16 v2, 0x40800000    # 4.0f

    invoke-virtual {v11, v2}, LE2/z;->r(F)V

    const v7, -0x4119999a    # -0.45f

    const/high16 v8, 0x3f800000    # 1.0f

    const v6, 0x3f0ccccd    # 0.55f

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v4, v11

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v2, 0x41500000    # 13.0f

    const/high16 v4, 0x41100000    # 9.0f

    invoke-virtual {v11, v2, v4}, LE2/z;->m(FF)V

    const/high16 v2, -0x40000000    # -2.0f

    invoke-virtual {v11, v2}, LE2/z;->j(F)V

    const/high16 v2, 0x41300000    # 11.0f

    const/high16 v4, 0x40e00000    # 7.0f

    invoke-virtual {v11, v2, v4}, LE2/z;->k(FF)V

    invoke-virtual {v11, v3}, LE2/z;->j(F)V

    invoke-virtual {v11, v3}, LE2/z;->r(F)V

    invoke-virtual {v11}, LE2/z;->f()V

    iget-object v2, v11, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/d;->d:Li0/f;

    return-object v0
.end method

.method public static final D()Li0/f;
    .locals 14

    const/high16 v0, 0x41300000    # 11.0f

    const/high16 v1, 0x40a00000    # 5.0f

    sget-object v2, Lp3/d;->e:Li0/f;

    if-eqz v2, :cond_0

    return-object v2

    :cond_0
    new-instance v2, Li0/e;

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-string v4, "Rounded.Mic"

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const/high16 v7, 0x41c00000    # 24.0f

    const/high16 v8, 0x41c00000    # 24.0f

    const-wide/16 v9, 0x0

    const/16 v13, 0x60

    move-object v3, v2

    invoke-direct/range {v3 .. v13}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v3, Li0/G;->a:I

    new-instance v3, Lc0/S;

    sget-wide v4, Lc0/u;->b:J

    invoke-direct {v3, v4, v5}, Lc0/S;-><init>(J)V

    const/high16 v4, 0x41400000    # 12.0f

    const/high16 v5, 0x41600000    # 14.0f

    invoke-static {v4, v5}, LB/j;->d(FF)LE2/z;

    move-result-object v4

    const/high16 v9, 0x40400000    # 3.0f

    const v10, -0x40547ae1    # -1.34f

    const/high16 v11, 0x40400000    # 3.0f

    const/high16 v12, -0x3fc00000    # -3.0f

    const v7, 0x3fd47ae1    # 1.66f

    const/4 v8, 0x0

    move-object v6, v4

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const/high16 v5, 0x41700000    # 15.0f

    invoke-virtual {v4, v5, v1}, LE2/z;->k(FF)V

    const v9, -0x40547ae1    # -1.34f

    const/high16 v10, -0x3fc00000    # -3.0f

    const/high16 v11, -0x3fc00000    # -3.0f

    const/4 v7, 0x0

    const v8, -0x402b851f    # -1.66f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v5, 0x4055c28f    # 3.34f

    const/high16 v6, 0x41100000    # 9.0f

    invoke-virtual {v4, v6, v5, v6, v1}, LE2/z;->n(FFFF)V

    const/high16 v1, 0x40c00000    # 6.0f

    invoke-virtual {v4, v1}, LE2/z;->r(F)V

    const v9, 0x3fab851f    # 1.34f

    const/high16 v10, 0x40400000    # 3.0f

    const/high16 v11, 0x40400000    # 3.0f

    const/high16 v12, 0x40400000    # 3.0f

    const v8, 0x3fd47ae1    # 1.66f

    move-object v6, v4

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v4}, LE2/z;->f()V

    const v1, 0x418f47ae    # 17.91f

    invoke-virtual {v4, v1, v0}, LE2/z;->m(FF)V

    const v9, -0x4099999a    # -0.9f

    const v10, 0x3eb851ec    # 0.36f

    const v11, -0x40851eb8    # -0.98f

    const v12, 0x3f59999a    # 0.85f

    const v7, -0x41051eb8    # -0.49f

    const/4 v8, 0x0

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x4167851f    # 14.47f

    const/high16 v10, 0x41800000    # 16.0f

    const/high16 v11, 0x41400000    # 12.0f

    const/high16 v12, 0x41800000    # 16.0f

    const v7, 0x418428f6    # 16.52f

    const v8, 0x41633333    # 14.2f

    invoke-virtual/range {v6 .. v12}, LE2/z;->g(FFFFFF)V

    const v1, -0x3f6f5c29    # -4.52f

    const v5, -0x4019999a    # -1.8f

    const v6, -0x3f623d71    # -4.93f

    const v7, -0x3f7b3333    # -4.15f

    invoke-virtual {v4, v1, v5, v6, v7}, LE2/z;->o(FFFF)V

    const v9, -0x41051eb8    # -0.49f

    const v10, -0x40a66666    # -0.85f

    const v11, -0x40851eb8    # -0.98f

    const v12, -0x40a66666    # -0.85f

    const v7, -0x425c28f6    # -0.08f

    const v8, -0x41051eb8    # -0.49f

    move-object v6, v4

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x40747ae1    # -1.09f

    const v10, 0x3f0a3d71    # 0.54f

    const/high16 v11, -0x40800000    # -1.0f

    const v12, 0x3f91eb85    # 1.14f

    const v7, -0x40e3d70a    # -0.61f

    const/4 v8, 0x0

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, 0x4038f5c3    # 2.89f

    const v10, 0x40ab3333    # 5.35f

    const v11, 0x40bd1eb8    # 5.91f

    const v12, 0x40b8f5c3    # 5.78f

    const v7, 0x3efae148    # 0.49f

    const/high16 v8, 0x40400000    # 3.0f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const/high16 v1, 0x41a00000    # 20.0f

    invoke-virtual {v4, v0, v1}, LE2/z;->k(FF)V

    const v9, 0x3ee66666    # 0.45f

    const/high16 v10, 0x3f800000    # 1.0f

    const/high16 v11, 0x3f800000    # 1.0f

    const/high16 v12, 0x3f800000    # 1.0f

    const/4 v7, 0x0

    const v8, 0x3f0ccccd    # 0.55f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const/high16 v0, -0x40800000    # -1.0f

    const/high16 v1, 0x3f800000    # 1.0f

    const v5, -0x4119999a    # -0.45f

    invoke-virtual {v4, v1, v5, v1, v0}, LE2/z;->o(FFFF)V

    const v0, -0x3ffae148    # -2.08f

    invoke-virtual {v4, v0}, LE2/z;->r(F)V

    const v9, 0x40ad70a4    # 5.42f

    const v10, -0x3fce147b    # -2.78f

    const v11, 0x40bd1eb8    # 5.91f

    const v12, -0x3f470a3d    # -5.78f

    const v7, 0x404147ae    # 3.02f

    const v8, -0x4123d70a    # -0.43f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    const v9, -0x413851ec    # -0.39f

    const v10, -0x406e147b    # -1.14f

    const/high16 v11, -0x40800000    # -1.0f

    const v12, -0x406e147b    # -1.14f

    const v7, 0x3dcccccd    # 0.1f

    const v8, -0x40e66666    # -0.6f

    invoke-virtual/range {v6 .. v12}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v4}, LE2/z;->f()V

    iget-object v0, v4, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v2, v0, v3}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v2}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/d;->e:Li0/f;

    return-object v0
.end method

.method public static final E(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {p0}, Lkotlinx/serialization/KSerializer;->getDescriptor()Lkotlinx/serialization/descriptors/SerialDescriptor;

    move-result-object v0

    invoke-interface {v0}, Lkotlinx/serialization/descriptors/SerialDescriptor;->i()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ld3/K;

    invoke-direct {v0, p0}, Ld3/K;-><init>(Lkotlinx/serialization/KSerializer;)V

    move-object p0, v0

    :goto_0
    return-object p0
.end method

.method public static final F()Li0/f;
    .locals 15

    sget-object v0, Lp3/d;->f:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Pause"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    const/high16 v2, 0x41000000    # 8.0f

    const/high16 v3, 0x41980000    # 19.0f

    invoke-static {v2, v3}, LB/j;->d(FF)LE2/z;

    move-result-object v2

    const/high16 v7, 0x40000000    # 2.0f

    const v8, -0x4099999a    # -0.9f

    const v5, 0x3f8ccccd    # 1.1f

    const/4 v6, 0x0

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, -0x40000000    # -2.0f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v3, 0x41200000    # 10.0f

    const/high16 v11, 0x40e00000    # 7.0f

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    const v7, -0x4099999a    # -0.9f

    const/high16 v8, -0x40000000    # -2.0f

    const/4 v5, 0x0

    const v6, -0x40733333    # -1.1f

    const/high16 v9, -0x40000000    # -2.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v12, -0x40000000    # -2.0f

    const v13, 0x3f666666    # 0.9f

    const/high16 v14, 0x40000000    # 2.0f

    invoke-virtual {v2, v12, v13, v12, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2, v3}, LE2/z;->r(F)V

    const v7, 0x3f666666    # 0.9f

    const/high16 v8, 0x40000000    # 2.0f

    const v6, 0x3f8ccccd    # 1.1f

    const/high16 v9, 0x40000000    # 2.0f

    const/high16 v10, 0x40000000    # 2.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const/high16 v4, 0x41600000    # 14.0f

    invoke-virtual {v2, v4, v11}, LE2/z;->m(FF)V

    invoke-virtual {v2, v3}, LE2/z;->r(F)V

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, -0x4099999a    # -0.9f

    invoke-virtual {v2, v14, v3, v14, v12}, LE2/z;->o(FFFF)V

    const/high16 v3, 0x41900000    # 18.0f

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    const v7, -0x4099999a    # -0.9f

    const/high16 v8, -0x40000000    # -2.0f

    const v6, -0x40733333    # -1.1f

    const/high16 v9, -0x40000000    # -2.0f

    const/high16 v10, -0x40000000    # -2.0f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v12, v13, v12, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/d;->f:Li0/f;

    return-object v0
.end method

.method public static final G()Li0/f;
    .locals 22

    const/high16 v0, 0x40800000    # 4.0f

    const/high16 v1, 0x3f800000    # 1.0f

    const/high16 v2, -0x40800000    # -1.0f

    const v3, 0x3fab851f    # 1.34f

    const/high16 v4, 0x41a00000    # 20.0f

    const v5, 0x40c4cccd    # 6.15f

    const v6, 0x404f5c29    # 3.24f

    const/high16 v7, -0x3fc00000    # -3.0f

    const/high16 v8, 0x41400000    # 12.0f

    const/high16 v9, 0x40400000    # 3.0f

    sget-object v10, Lp3/d;->g:Li0/f;

    if-eqz v10, :cond_0

    return-object v10

    :cond_0
    new-instance v10, Li0/e;

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-string v12, "Rounded.Radio"

    const/high16 v13, 0x41c00000    # 24.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const/high16 v16, 0x41c00000    # 24.0f

    const-wide/16 v17, 0x0

    const/16 v21, 0x60

    move-object v11, v10

    invoke-direct/range {v11 .. v21}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v11, Li0/G;->a:I

    new-instance v11, Lc0/S;

    sget-wide v12, Lc0/u;->b:J

    invoke-direct {v11, v12, v13}, Lc0/S;-><init>(J)V

    invoke-static {v6, v5}, LB/j;->d(FF)LE2/z;

    move-result-object v12

    const/high16 v17, 0x40000000    # 2.0f

    const v18, 0x40e570a4    # 7.17f

    const/high16 v19, 0x40000000    # 2.0f

    const/high16 v20, 0x41000000    # 8.0f

    const v15, 0x4020a3d7    # 2.51f

    const v16, 0x40cdc28f    # 6.43f

    move-object v14, v12

    invoke-virtual/range {v14 .. v20}, LE2/z;->g(FFFFFF)V

    invoke-virtual {v12, v8}, LE2/z;->r(F)V

    const v17, 0x3f666666    # 0.9f

    const/high16 v18, 0x40000000    # 2.0f

    const/high16 v20, 0x40000000    # 2.0f

    const/4 v15, 0x0

    const v16, 0x3f8ccccd    # 1.1f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const/high16 v13, 0x41800000    # 16.0f

    invoke-virtual {v12, v13}, LE2/z;->j(F)V

    const/high16 v17, 0x40000000    # 2.0f

    const v18, -0x4099999a    # -0.9f

    const/high16 v20, -0x40000000    # -2.0f

    const v15, 0x3f8e147b    # 1.11f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const/high16 v13, 0x41b00000    # 22.0f

    const/high16 v14, 0x41000000    # 8.0f

    invoke-virtual {v12, v13, v14}, LE2/z;->k(FF)V

    const v17, -0x4099999a    # -0.9f

    const/high16 v18, -0x40000000    # -2.0f

    const/high16 v19, -0x40000000    # -2.0f

    const/4 v15, 0x0

    const v16, -0x40733333    # -1.1f

    move-object v14, v12

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const v13, 0x4104cccd    # 8.3f

    const/high16 v14, 0x40c00000    # 6.0f

    invoke-virtual {v12, v13, v14}, LE2/z;->k(FF)V

    const v13, 0x40edc28f    # 7.43f

    invoke-virtual {v12, v13, v7}, LE2/z;->l(FF)V

    const v17, 0x3f2e147b    # 0.68f

    const v18, -0x40ca3d71    # -0.71f

    const v19, 0x3efae148    # 0.49f

    const v20, -0x406a3d71    # -1.17f

    const v15, 0x3eeb851f    # 0.46f

    const v16, -0x41bd70a4    # -0.19f

    move-object v14, v12

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const v17, -0x40ca3d71    # -0.71f

    const v18, -0x40d1eb85    # -0.68f

    const v19, -0x406a3d71    # -1.17f

    const v20, -0x41051eb8    # -0.49f

    const v15, -0x41bd70a4    # -0.19f

    const v16, -0x41147ae1    # -0.46f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v6, v5}, LE2/z;->k(FF)V

    invoke-virtual {v12}, LE2/z;->f()V

    const/high16 v5, 0x40e00000    # 7.0f

    invoke-virtual {v12, v5, v4}, LE2/z;->m(FF)V

    const/high16 v17, -0x3fc00000    # -3.0f

    const v18, -0x40547ae1    # -1.34f

    const/high16 v19, -0x3fc00000    # -3.0f

    const/high16 v20, -0x3fc00000    # -3.0f

    const v15, -0x402b851f    # -1.66f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v3, v7, v9, v7}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v9, v3, v9, v9}, LE2/z;->o(FFFF)V

    const v3, -0x40547ae1    # -1.34f

    invoke-virtual {v12, v3, v9, v7, v9}, LE2/z;->o(FFFF)V

    invoke-virtual {v12}, LE2/z;->f()V

    invoke-virtual {v12, v4, v8}, LE2/z;->m(FF)V

    const/high16 v3, -0x40000000    # -2.0f

    invoke-virtual {v12, v3}, LE2/z;->j(F)V

    invoke-virtual {v12, v2}, LE2/z;->r(F)V

    const v17, -0x4119999a    # -0.45f

    const/high16 v18, -0x40800000    # -1.0f

    const/high16 v19, -0x40800000    # -1.0f

    const/high16 v20, -0x40800000    # -1.0f

    const/4 v15, 0x0

    const v16, -0x40f33333    # -0.55f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const v3, 0x3ee66666    # 0.45f

    invoke-virtual {v12, v2, v3, v2, v1}, LE2/z;->o(FFFF)V

    invoke-virtual {v12, v1}, LE2/z;->r(F)V

    invoke-virtual {v12, v0, v8}, LE2/z;->k(FF)V

    const/high16 v1, 0x41100000    # 9.0f

    invoke-virtual {v12, v0, v1}, LE2/z;->k(FF)V

    const v17, 0x3ee66666    # 0.45f

    const/high16 v19, 0x3f800000    # 1.0f

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    const/high16 v0, 0x41600000    # 14.0f

    invoke-virtual {v12, v0}, LE2/z;->j(F)V

    const/high16 v17, 0x3f800000    # 1.0f

    const v18, 0x3ee66666    # 0.45f

    const/high16 v20, 0x3f800000    # 1.0f

    const v15, 0x3f0ccccd    # 0.55f

    const/16 v16, 0x0

    invoke-virtual/range {v14 .. v20}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v12, v9}, LE2/z;->r(F)V

    invoke-virtual {v12}, LE2/z;->f()V

    iget-object v0, v12, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v10, v0, v11}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v10}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/d;->g:Li0/f;

    return-object v0
.end method

.method public static final H()Li0/f;
    .locals 12

    sget-object v0, Lp3/d;->h:Li0/f;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Li0/e;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v2, "Rounded.Shuffle"

    const/high16 v3, 0x41c00000    # 24.0f

    const/high16 v4, 0x41c00000    # 24.0f

    const/high16 v5, 0x41c00000    # 24.0f

    const/high16 v6, 0x41c00000    # 24.0f

    const-wide/16 v7, 0x0

    const/16 v11, 0x60

    move-object v1, v0

    invoke-direct/range {v1 .. v11}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Li0/G;->a:I

    new-instance v1, Lc0/S;

    sget-wide v2, Lc0/u;->b:J

    invoke-direct {v1, v2, v3}, Lc0/S;-><init>(J)V

    new-instance v2, LE2/z;

    const/4 v3, 0x3

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LE2/z;-><init>(IZ)V

    const v3, 0x412970a4    # 10.59f

    const v4, 0x4112b852    # 9.17f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const v3, 0x40c3d70a    # 6.12f

    const v11, 0x40966666    # 4.7f

    invoke-virtual {v2, v3, v11}, LE2/z;->k(FF)V

    const v7, -0x407d70a4    # -1.02f

    const v8, -0x413851ec    # -0.39f

    const v5, -0x413851ec    # -0.39f

    const v6, -0x413851ec    # -0.39f

    const v9, -0x404b851f    # -1.41f

    const/4 v10, 0x0

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, -0x413851ec    # -0.39f

    const v8, 0x3f828f5c    # 1.02f

    const v6, 0x3ec7ae14    # 0.39f

    const/4 v9, 0x0

    const v10, 0x3fb47ae1    # 1.41f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v3, 0x408eb852    # 4.46f

    invoke-virtual {v2, v3, v3}, LE2/z;->l(FF)V

    const v3, 0x3fb5c28f    # 1.42f

    const v4, -0x404ccccd    # -1.4f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const v3, 0x4175999a    # 15.35f

    const v4, 0x409b3333    # 4.85f

    invoke-virtual {v2, v3, v4}, LE2/z;->m(FF)V

    const v3, 0x3f9851ec    # 1.19f

    invoke-virtual {v2, v3, v3}, LE2/z;->l(FF)V

    const v4, 0x418f0a3d    # 17.88f

    invoke-virtual {v2, v11, v4}, LE2/z;->k(FF)V

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v7, 0x3f828f5c    # 1.02f

    const v8, 0x3ec7ae14    # 0.39f

    const v5, 0x3ec7ae14    # 0.39f

    const v9, 0x3fb47ae1    # 1.41f

    const/4 v10, 0x0

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x418fae14    # 17.96f

    const v5, 0x40eeb852    # 7.46f

    invoke-virtual {v2, v4, v5}, LE2/z;->k(FF)V

    invoke-virtual {v2, v3, v3}, LE2/z;->l(FF)V

    const v7, 0x3f59999a    # 0.85f

    const v8, 0x3db851ec    # 0.09f

    const v5, 0x3e9eb852    # 0.31f

    const v6, 0x3e9eb852    # 0.31f

    const v9, 0x3f59999a    # 0.85f

    const v10, -0x4147ae14    # -0.36f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const/high16 v4, 0x41a00000    # 20.0f

    const/high16 v5, 0x40900000    # 4.5f

    invoke-virtual {v2, v4, v5}, LE2/z;->k(FF)V

    const v7, -0x419eb852    # -0.22f

    const/high16 v8, -0x41000000    # -0.5f

    const/4 v5, 0x0

    const v6, -0x4170a3d7    # -0.28f

    const/high16 v9, -0x41000000    # -0.5f

    const/high16 v10, -0x41000000    # -0.5f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v11, -0x3f8d70a4    # -3.79f

    invoke-virtual {v2, v11}, LE2/z;->j(F)V

    const v7, -0x40d47ae1    # -0.67f

    const v8, 0x3f0a3d71    # 0.54f

    const v5, -0x4119999a    # -0.45f

    const/4 v6, 0x0

    const v9, -0x4147ae14    # -0.36f

    const v10, 0x3f59999a    # 0.85f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2}, LE2/z;->f()V

    const v4, 0x416d47ae    # 14.83f

    const v5, 0x41568f5c    # 13.41f

    invoke-virtual {v2, v4, v5}, LE2/z;->m(FF)V

    const v4, -0x404b851f    # -1.41f

    const v5, 0x3fb47ae1    # 1.41f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v4, 0x404851ec    # 3.13f

    invoke-virtual {v2, v4, v4}, LE2/z;->l(FF)V

    const v4, -0x40666666    # -1.2f

    const v5, 0x3f99999a    # 1.2f

    invoke-virtual {v2, v4, v5}, LE2/z;->l(FF)V

    const v7, -0x4247ae14    # -0.09f

    const v8, 0x3f59999a    # 0.85f

    const v5, -0x416147ae    # -0.31f

    const v6, 0x3e9eb852    # 0.31f

    const v9, 0x3eb851ec    # 0.36f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, 0x40728f5c    # 3.79f

    invoke-virtual {v2, v4}, LE2/z;->j(F)V

    const/high16 v7, 0x3f000000    # 0.5f

    const v8, -0x419eb852    # -0.22f

    const v5, 0x3e8f5c29    # 0.28f

    const/4 v6, 0x0

    const/high16 v9, 0x3f000000    # 0.5f

    const/high16 v10, -0x41000000    # -0.5f

    move-object v4, v2

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v2, v11}, LE2/z;->r(F)V

    const v7, -0x40f5c28f    # -0.54f

    const v8, -0x40d47ae1    # -0.67f

    const/4 v5, 0x0

    const v6, -0x4119999a    # -0.45f

    const v9, -0x40a66666    # -0.85f

    const v10, -0x414ccccd    # -0.35f

    invoke-virtual/range {v4 .. v10}, LE2/z;->h(FFFFFF)V

    const v4, -0x4067ae14    # -1.19f

    invoke-virtual {v2, v4, v3}, LE2/z;->l(FF)V

    const v3, -0x3fb7ae14    # -3.13f

    const v4, -0x3fb70a3d    # -3.14f

    invoke-virtual {v2, v3, v4}, LE2/z;->l(FF)V

    invoke-virtual {v2}, LE2/z;->f()V

    iget-object v2, v2, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v0, v2, v1}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v0}, Li0/e;->b()Li0/f;

    move-result-object v0

    sput-object v0, Lp3/d;->h:Li0/f;

    return-object v0
.end method

.method public static final I(LC/X;Z)Z
    .locals 4

    iget-object v0, p0, LC/X;->d:Ly/b0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ly/b0;->c()Ls0/r;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Landroid/support/v4/media/session/b;->c0(Ls0/r;)Lb0/d;

    move-result-object v0

    invoke-virtual {p0, p1}, LC/X;->i(Z)J

    move-result-wide p0

    invoke-static {p0, p1}, Lb0/c;->d(J)F

    move-result v2

    iget v3, v0, Lb0/d;->a:F

    cmpg-float v3, v3, v2

    if-gtz v3, :cond_0

    iget v3, v0, Lb0/d;->c:F

    cmpg-float v2, v2, v3

    if-gtz v2, :cond_0

    invoke-static {p0, p1}, Lb0/c;->e(J)F

    move-result p0

    iget p1, v0, Lb0/d;->b:F

    cmpg-float p1, p1, p0

    if-gtz p1, :cond_0

    iget p1, v0, Lb0/d;->d:F

    cmpg-float p0, p0, p1

    if-gtz p0, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public static J()Z
    .locals 1

    sget-boolean v0, Lp3/e;->d:Z

    return v0
.end method

.method public static K(C)Z
    .locals 1

    invoke-static {p0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0}, Ljava/lang/Character;->isSpaceChar(C)Z

    move-result p0

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static final L(FFF)F
    .locals 1

    const/4 v0, 0x1

    int-to-float v0, v0

    sub-float/2addr v0, p2

    mul-float/2addr v0, p0

    mul-float/2addr p2, p1

    add-float/2addr p2, v0

    return p2
.end method

.method public static M(LY1/j;)LY1/j;
    .locals 1

    instance-of v0, p0, LY1/m;

    if-nez v0, :cond_2

    instance-of v0, p0, LY1/k;

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p0, Ljava/io/Serializable;

    if-eqz v0, :cond_1

    new-instance v0, LY1/k;

    invoke-direct {v0, p0}, LY1/k;-><init>(LY1/j;)V

    goto :goto_0

    :cond_1
    new-instance v0, LY1/m;

    invoke-direct {v0, p0}, LY1/m;-><init>(LY1/j;)V

    :goto_0
    return-object v0

    :cond_2
    :goto_1
    return-object p0
.end method

.method public static final N(Ld1/S;LD2/c;LJ/p;I)Ld/i;
    .locals 12

    const p3, -0x53f413f7

    invoke-virtual {p2, p3}, LJ/p;->W(I)V

    invoke-static {p0, p2}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    invoke-static {p1, p2}, LJ/d;->R(Ljava/lang/Object;LJ/p;)LJ/c0;

    move-result-object v5

    const/4 p1, 0x0

    new-array v6, p1, [Ljava/lang/Object;

    sget-object v8, Ld/b;->f:Ld/b;

    const/4 v11, 0x6

    const/4 v7, 0x0

    const/16 v10, 0xc00

    move-object v9, p2

    invoke-static/range {v6 .. v11}, Lp3/l;->Z([Ljava/lang/Object;LA/A;LD2/a;LJ/p;II)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    sget-object v0, Ld/g;->a:LJ/z;

    const v0, 0x548547d7

    invoke-virtual {p2, v0}, LJ/p;->W(I)V

    sget-object v0, Ld/g;->a:LJ/z;

    invoke-virtual {p2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf/f;

    if-nez v0, :cond_2

    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {p2, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    if-eqz v1, :cond_1

    instance-of v1, v0, Lf/f;

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_1
    check-cast v0, Lf/f;

    :cond_2
    invoke-virtual {p2, p1}, LJ/p;->q(Z)V

    if-eqz v0, :cond_7

    check-cast v0, Lc/l;

    const v1, -0x63b461e4

    invoke-virtual {p2, v1}, LJ/p;->W(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LJ/l;->a:LJ/W;

    if-ne v1, v2, :cond_3

    new-instance v1, Ld/a;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_3
    check-cast v1, Ld/a;

    invoke-virtual {p2, p1}, LJ/p;->q(Z)V

    const v3, -0x63b4619a

    invoke-virtual {p2, v3}, LJ/p;->W(I)V

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v2, :cond_4

    new-instance v3, Ld/i;

    invoke-direct {v3, v1}, Ld/i;-><init>(Ld/a;)V

    invoke-virtual {p2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    move-object v7, v3

    check-cast v7, Ld/i;

    invoke-virtual {p2, p1}, LJ/p;->q(Z)V

    const v3, -0x63b4608e

    invoke-virtual {p2, v3}, LJ/p;->W(I)V

    invoke-virtual {p2, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    iget-object v8, v0, Lc/l;->k:Lc/k;

    invoke-virtual {p2, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v3

    invoke-virtual {p2, p3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {p2, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {p2, v5}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_5

    if-ne v3, v2, :cond_6

    :cond_5
    new-instance v9, LA/a;

    const/4 v6, 0x2

    move-object v0, v9

    move-object v2, v8

    move-object v3, p3

    move-object v4, p0

    invoke-direct/range {v0 .. v6}, LA/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    move-object v3, v9

    :cond_6
    check-cast v3, LD2/c;

    invoke-virtual {p2, p1}, LJ/p;->q(Z)V

    invoke-static {v8, p3, p0, v3, p2}, LJ/d;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-virtual {p2, p1}, LJ/p;->q(Z)V

    return-object v7

    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final O(LD0/J;LP0/k;)LD0/J;
    .locals 26

    move-object/from16 v0, p0

    new-instance v2, LD0/J;

    iget-object v3, v0, LD0/J;->a:LD0/B;

    sget-object v4, LD0/D;->d:LO0/l;

    iget-object v4, v3, LD0/B;->a:LO0/l;

    sget-object v5, LD0/C;->e:LD0/C;

    sget-object v6, LO0/j;->a:LO0/j;

    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_0

    :goto_0
    move-object v6, v4

    goto :goto_1

    :cond_0
    invoke-virtual {v5}, LD0/C;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LO0/l;

    goto :goto_0

    :goto_1
    iget-wide v4, v3, LD0/B;->b:J

    invoke-static {v4, v5}, Lp3/l;->U(J)Z

    move-result v7

    if-eqz v7, :cond_1

    sget-wide v4, LD0/D;->a:J

    :cond_1
    move-wide v7, v4

    iget-object v4, v3, LD0/B;->c:LI0/y;

    if-nez v4, :cond_2

    sget-object v4, LI0/y;->h:LI0/y;

    :cond_2
    move-object v9, v4

    iget-object v4, v3, LD0/B;->d:LI0/s;

    if-eqz v4, :cond_3

    iget v4, v4, LI0/s;->a:I

    goto :goto_2

    :cond_3
    const/4 v4, 0x0

    :goto_2
    new-instance v10, LI0/s;

    invoke-direct {v10, v4}, LI0/s;-><init>(I)V

    iget-object v4, v3, LD0/B;->e:LI0/t;

    if-eqz v4, :cond_4

    iget v4, v4, LI0/t;->a:I

    goto :goto_3

    :cond_4
    const/4 v4, 0x1

    :goto_3
    new-instance v11, LI0/t;

    invoke-direct {v11, v4}, LI0/t;-><init>(I)V

    iget-object v4, v3, LD0/B;->f:LI0/l;

    if-nez v4, :cond_5

    sget-object v4, LI0/l;->d:LI0/i;

    :cond_5
    move-object v12, v4

    iget-object v4, v3, LD0/B;->g:Ljava/lang/String;

    if-nez v4, :cond_6

    const-string v4, ""

    :cond_6
    move-object v13, v4

    iget-wide v14, v3, LD0/B;->h:J

    invoke-static {v14, v15}, Lp3/l;->U(J)Z

    move-result v4

    if-eqz v4, :cond_7

    sget-wide v14, LD0/D;->b:J

    :cond_7
    iget-object v4, v3, LD0/B;->i:LO0/a;

    if-eqz v4, :cond_8

    iget v4, v4, LO0/a;->a:F

    goto :goto_4

    :cond_8
    const/4 v4, 0x0

    :goto_4
    new-instance v1, LO0/a;

    invoke-direct {v1, v4}, LO0/a;-><init>(F)V

    iget-object v4, v3, LD0/B;->j:LO0/m;

    if-nez v4, :cond_9

    sget-object v4, LO0/m;->c:LO0/m;

    :cond_9
    move-object/from16 v17, v4

    iget-object v4, v3, LD0/B;->k:LK0/b;

    if-nez v4, :cond_c

    sget-object v4, LK0/b;->f:LK0/b;

    sget-object v4, LK0/c;->a:LI0/h;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v5

    move-object/from16 v24, v2

    iget-object v2, v4, LI0/h;->g:Ljava/lang/Object;

    check-cast v2, LI0/E;

    monitor-enter v2

    :try_start_0
    iget-object v0, v4, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, LK0/b;

    if-eqz v0, :cond_a

    move-object/from16 v18, v0

    iget-object v0, v4, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/LocaleList;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v5, v0, :cond_a

    monitor-exit v2

    move-wide/from16 v19, v14

    move-object/from16 v0, v18

    move-object/from16 v18, v1

    goto :goto_7

    :cond_a
    :try_start_1
    invoke-virtual {v5}, Landroid/os/LocaleList;->size()I

    move-result v0

    move-object/from16 v18, v1

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    move-wide/from16 v19, v14

    const/4 v14, 0x0

    :goto_5
    if-ge v14, v0, :cond_b

    new-instance v15, LK0/a;

    move/from16 v16, v0

    invoke-virtual {v5, v14}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object v0

    invoke-direct {v15, v0}, LK0/a;-><init>(Ljava/util/Locale;)V

    invoke-virtual {v1, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x1

    add-int/2addr v14, v0

    move/from16 v0, v16

    goto :goto_5

    :catchall_0
    move-exception v0

    goto :goto_6

    :cond_b
    new-instance v0, LK0/b;

    invoke-direct {v0, v1}, LK0/b;-><init>(Ljava/util/List;)V

    iput-object v5, v4, LI0/h;->e:Ljava/lang/Object;

    iput-object v0, v4, LI0/h;->f:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    goto :goto_7

    :goto_6
    monitor-exit v2

    throw v0

    :cond_c
    move-object/from16 v18, v1

    move-object/from16 v24, v2

    move-wide/from16 v19, v14

    move-object v0, v4

    :goto_7
    iget-wide v1, v3, LD0/B;->l:J

    const-wide/16 v4, 0x10

    cmp-long v4, v1, v4

    if-eqz v4, :cond_d

    goto :goto_8

    :cond_d
    sget-wide v1, LD0/D;->c:J

    :goto_8
    iget-object v4, v3, LD0/B;->m:LO0/h;

    if-nez v4, :cond_e

    sget-object v4, LO0/h;->b:LO0/h;

    :cond_e
    move-object/from16 v21, v4

    iget-object v4, v3, LD0/B;->n:Lc0/O;

    if-nez v4, :cond_f

    sget-object v4, Lc0/O;->d:Lc0/O;

    :cond_f
    move-object/from16 v22, v4

    iget-object v3, v3, LD0/B;->o:Le0/c;

    if-nez v3, :cond_10

    sget-object v3, Le0/f;->b:Le0/f;

    :cond_10
    move-object/from16 v23, v3

    new-instance v3, LD0/B;

    move-object v5, v3

    move-wide/from16 v14, v19

    move-object/from16 v16, v18

    move-object/from16 v18, v0

    move-wide/from16 v19, v1

    invoke-direct/range {v5 .. v23}, LD0/B;-><init>(LO0/l;JLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;Le0/c;)V

    sget v0, LD0/u;->b:I

    new-instance v0, LD0/t;

    move-object/from16 v1, p0

    iget-object v2, v1, LD0/J;->b:LD0/t;

    iget v4, v2, LD0/t;->a:I

    const/high16 v5, -0x80000000

    invoke-static {v4, v5}, LO0/g;->a(II)Z

    move-result v4

    const/4 v6, 0x5

    if-eqz v4, :cond_11

    move v7, v6

    goto :goto_9

    :cond_11
    iget v4, v2, LD0/t;->a:I

    move v7, v4

    :goto_9
    iget v4, v2, LD0/t;->b:I

    const/4 v8, 0x3

    invoke-static {v4, v8}, LO0/i;->a(II)Z

    move-result v8

    if-eqz v8, :cond_14

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_13

    const/4 v8, 0x1

    if-ne v4, v8, :cond_12

    move/from16 v25, v8

    move v8, v6

    move/from16 v6, v25

    goto :goto_b

    :cond_12
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_13
    const/4 v4, 0x4

    move v8, v4

    const/4 v6, 0x1

    goto :goto_b

    :cond_14
    invoke-static {v4, v5}, LO0/i;->a(II)Z

    move-result v6

    if-eqz v6, :cond_17

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_16

    const/4 v6, 0x1

    if-ne v4, v6, :cond_15

    const/4 v4, 0x2

    :goto_a
    move v8, v4

    goto :goto_b

    :cond_15
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_16
    const/4 v6, 0x1

    move v8, v6

    goto :goto_b

    :cond_17
    const/4 v6, 0x1

    goto :goto_a

    :goto_b
    iget-wide v9, v2, LD0/t;->c:J

    invoke-static {v9, v10}, Lp3/l;->U(J)Z

    move-result v4

    if-eqz v4, :cond_18

    sget-wide v9, LD0/u;->a:J

    :cond_18
    iget-object v4, v2, LD0/t;->d:LO0/n;

    if-nez v4, :cond_19

    sget-object v4, LO0/n;->c:LO0/n;

    :cond_19
    move-object v11, v4

    iget v4, v2, LD0/t;->g:I

    if-nez v4, :cond_1a

    sget v4, Lp3/l;->o:I

    :cond_1a
    move v12, v4

    iget v4, v2, LD0/t;->h:I

    invoke-static {v4, v5}, Landroid/support/v4/media/session/b;->J(II)Z

    move-result v5

    if-eqz v5, :cond_1b

    move v13, v6

    goto :goto_c

    :cond_1b
    move v13, v4

    :goto_c
    iget-object v4, v2, LD0/t;->i:LO0/o;

    if-nez v4, :cond_1c

    sget-object v4, LO0/o;->c:LO0/o;

    :cond_1c
    move-object v14, v4

    iget-object v15, v2, LD0/t;->e:LD0/v;

    iget-object v2, v2, LD0/t;->f:LO0/e;

    move-object v4, v0

    move v5, v7

    move v6, v8

    move-wide v7, v9

    move-object v9, v11

    move-object v10, v15

    move-object v11, v2

    invoke-direct/range {v4 .. v14}, LD0/t;-><init>(IIJLO0/n;LD0/v;LO0/e;IILO0/o;)V

    iget-object v1, v1, LD0/J;->c:LD0/w;

    move-object/from16 v2, v24

    invoke-direct {v2, v3, v0, v1}, LD0/J;-><init>(LD0/B;LD0/t;LD0/w;)V

    return-object v2
.end method

.method public static final P(LK/D;II)V
    .locals 3

    const/4 v0, 0x1

    shl-int/2addr v0, p1

    iget v1, p0, LK/D;->v:I

    and-int v2, v1, v0

    if-nez v2, :cond_0

    or-int/2addr v0, v1

    iput v0, p0, LK/D;->v:I

    iget-object v0, p0, LK/D;->r:[I

    iget v1, p0, LK/D;->s:I

    invoke-virtual {p0}, LK/D;->h0()LK/C;

    move-result-object p0

    iget p0, p0, LK/C;->a:I

    sub-int/2addr v1, p0

    add-int/2addr v1, p1

    aput p2, v0, v1

    return-void

    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Already pushed argument "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LK/D;->h0()LK/C;

    move-result-object p0

    invoke-virtual {p0, p1}, LK/C;->b(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LJ/d;->Y(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final Q(LK/D;ILjava/lang/Object;)V
    .locals 3

    const/4 v0, 0x1

    shl-int/2addr v0, p1

    iget v1, p0, LK/D;->w:I

    and-int v2, v1, v0

    if-nez v2, :cond_0

    or-int/2addr v0, v1

    iput v0, p0, LK/D;->w:I

    iget-object v0, p0, LK/D;->t:[Ljava/lang/Object;

    iget v1, p0, LK/D;->u:I

    invoke-virtual {p0}, LK/D;->h0()LK/C;

    move-result-object p0

    iget p0, p0, LK/C;->b:I

    sub-int/2addr v1, p0

    add-int/2addr v1, p1

    aput-object p2, v0, v1

    return-void

    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Already pushed argument "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LK/D;->h0()LK/C;

    move-result-object p0

    invoke-virtual {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, LJ/d;->Y(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public static final R(J)J
    .locals 3

    const/16 v0, 0x20

    shr-long v0, p0, v0

    long-to-int v0, v0

    int-to-float v0, v0

    const-wide v1, 0xffffffffL

    and-long/2addr p0, v1

    long-to-int p0, p0

    int-to-float p0, p0

    invoke-static {v0, p0}, Lp3/d;->m(FF)J

    move-result-wide p0

    return-wide p0
.end method

.method public static final a(Lcom/ar/music/app/data/Album;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V
    .locals 26

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p5

    move/from16 v15, p6

    const-string v4, "album"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "state"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "vm"

    invoke-static {v4, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v4, 0x209bd710

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v15, 0x6

    if-nez v4, :cond_2

    and-int/lit8 v4, v15, 0x8

    if-nez v4, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_1

    :cond_1
    const/4 v4, 0x2

    :goto_1
    or-int/2addr v4, v15

    goto :goto_2

    :cond_2
    move v4, v15

    :goto_2
    and-int/lit8 v6, v15, 0x30

    if-nez v6, :cond_5

    and-int/lit8 v6, v15, 0x40

    if-nez v6, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    :goto_3
    if-eqz v6, :cond_4

    const/16 v6, 0x20

    goto :goto_4

    :cond_4
    const/16 v6, 0x10

    :goto_4
    or-int/2addr v4, v6

    :cond_5
    and-int/lit16 v6, v15, 0x180

    const/16 v7, 0x100

    if-nez v6, :cond_8

    and-int/lit16 v6, v15, 0x200

    if-nez v6, :cond_6

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_5

    :cond_6
    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    :goto_5
    if-eqz v6, :cond_7

    move v6, v7

    goto :goto_6

    :cond_7
    const/16 v6, 0x80

    :goto_6
    or-int/2addr v4, v6

    :cond_8
    or-int/lit16 v4, v4, 0xc00

    and-int/lit16 v6, v15, 0x6000

    move/from16 v14, p4

    if-nez v6, :cond_a

    invoke-virtual {v0, v14}, LJ/p;->d(F)Z

    move-result v6

    if-eqz v6, :cond_9

    const/16 v6, 0x4000

    goto :goto_7

    :cond_9
    const/16 v6, 0x2000

    :goto_7
    or-int/2addr v4, v6

    :cond_a
    and-int/lit16 v6, v4, 0x2493

    const/16 v8, 0x2492

    if-ne v6, v8, :cond_c

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v6

    if-nez v6, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object/from16 v4, p3

    goto/16 :goto_11

    :cond_c
    :goto_8
    sget-object v21, LV/n;->a:LV/n;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getTrackIds()Ljava/util/List;

    move-result-object v6

    iget-object v8, v2, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v6, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v8

    const/4 v10, 0x1

    if-eqz v8, :cond_d

    iget-boolean v8, v2, LV1/j4;->F:Z

    if-eqz v8, :cond_d

    move/from16 v17, v10

    goto :goto_9

    :cond_d
    const/16 v17, 0x0

    :goto_9
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getTitle()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getArtistName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getArtStyle()Ljava/lang/String;

    move-result-object v12

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getPaletteKey()Ljava/lang/String;

    move-result-object v13

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getArtworkUrl()Ljava/lang/String;

    move-result-object v22

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getTrackIds()Ljava/util/List;

    move-result-object v16

    invoke-interface/range {v16 .. v16}, Ljava/util/List;->size()I

    move-result v9

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Album;->getTrackIds()Ljava/util/List;

    move-result-object v16

    invoke-interface/range {v16 .. v16}, Ljava/util/List;->size()I

    move-result v5

    if-ne v5, v10, :cond_e

    const-string v5, "song"

    goto :goto_a

    :cond_e
    const-string v5, "songs"

    :goto_a
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v9, " "

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " \u00b7 AR Stream"

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v23

    const v5, 0xed83ef

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    and-int/lit16 v5, v4, 0x380

    if-eq v5, v7, :cond_10

    and-int/lit16 v9, v4, 0x200

    if-eqz v9, :cond_f

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_f

    goto :goto_b

    :cond_f
    const/4 v9, 0x0

    goto :goto_c

    :cond_10
    :goto_b
    const/4 v9, 0x1

    :goto_c
    and-int/lit8 v10, v4, 0xe

    const/4 v7, 0x4

    if-eq v10, v7, :cond_12

    and-int/lit8 v7, v4, 0x8

    if-eqz v7, :cond_11

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_11

    goto :goto_d

    :cond_11
    const/4 v7, 0x0

    goto :goto_e

    :cond_12
    :goto_d
    const/4 v7, 0x1

    :goto_e
    or-int/2addr v7, v9

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v9

    sget-object v10, LJ/l;->a:LJ/W;

    if-nez v7, :cond_13

    if-ne v9, v10, :cond_14

    :cond_13
    new-instance v9, LV1/O;

    const/4 v7, 0x0

    invoke-direct {v9, v3, v1, v7}, LV1/O;-><init>(LV1/S2;Lcom/ar/music/app/data/Album;I)V

    invoke-virtual {v0, v9}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_14
    move-object/from16 v24, v9

    check-cast v24, LD2/a;

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, LJ/p;->q(Z)V

    const v7, 0xed8aeb

    invoke-virtual {v0, v7}, LJ/p;->V(I)V

    invoke-virtual {v0, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    const/16 v9, 0x100

    if-eq v5, v9, :cond_16

    and-int/lit16 v5, v4, 0x200

    if-eqz v5, :cond_15

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_15

    goto :goto_f

    :cond_15
    const/16 v16, 0x0

    goto :goto_10

    :cond_16
    :goto_f
    const/16 v16, 0x1

    :goto_10
    or-int v5, v7, v16

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_17

    if-ne v7, v10, :cond_18

    :cond_17
    new-instance v7, LV1/U;

    const/4 v5, 0x0

    invoke-direct {v7, v6, v3, v5}, LV1/U;-><init>(Ljava/util/List;LV1/S2;I)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_18
    move-object/from16 v25, v7

    check-cast v25, LD2/a;

    const/4 v5, 0x0

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    shl-int/lit8 v5, v4, 0x3

    const v6, 0xe000

    and-int/2addr v5, v6

    const/high16 v6, 0x180000

    or-int/2addr v5, v6

    shl-int/lit8 v4, v4, 0xc

    const/high16 v6, 0xe000000

    and-int/2addr v4, v6

    or-int v18, v5, v4

    const-string v10, "ALBUM"

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x1000

    move-object v4, v8

    move-object v5, v11

    move-object v6, v12

    move-object v7, v13

    move-object/from16 v8, v21

    move-object/from16 v9, v22

    move-object/from16 v11, v23

    move/from16 v12, p4

    move-object/from16 v13, v24

    move-object/from16 v14, v25

    move/from16 v15, v17

    move-object/from16 v17, p5

    invoke-static/range {v4 .. v20}, Lp3/d;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLD2/a;LD2/a;ZZLJ/p;III)V

    move-object/from16 v4, v21

    :goto_11
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_19

    new-instance v9, LV1/V;

    const/4 v7, 0x0

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v7}, LV1/V;-><init>(Ljava/lang/Object;LV1/j4;LV1/S2;LV/q;FII)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_19
    return-void
.end method

.method public static final b(Lcom/ar/music/app/data/Artist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V
    .locals 33

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v0, p5

    move/from16 v4, p6

    const-string v6, "artist"

    invoke-static {v6, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v6, "state"

    invoke-static {v6, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v6, "vm"

    invoke-static {v6, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v6, 0x625aa48

    invoke-virtual {v0, v6}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v6, v4, 0x6

    const/4 v7, 0x4

    if-nez v6, :cond_2

    and-int/lit8 v6, v4, 0x8

    if-nez v6, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    :goto_0
    if-eqz v6, :cond_1

    move v6, v7

    goto :goto_1

    :cond_1
    const/4 v6, 0x2

    :goto_1
    or-int/2addr v6, v4

    goto :goto_2

    :cond_2
    move v6, v4

    :goto_2
    and-int/lit16 v8, v4, 0x180

    if-nez v8, :cond_5

    and-int/lit16 v8, v4, 0x200

    if-nez v8, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    :goto_3
    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_4

    :cond_4
    const/16 v8, 0x80

    :goto_4
    or-int/2addr v6, v8

    :cond_5
    and-int/lit16 v8, v4, 0xc00

    const/16 v14, 0x800

    if-nez v8, :cond_8

    and-int/lit16 v8, v4, 0x1000

    if-nez v8, :cond_6

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    goto :goto_5

    :cond_6
    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v8

    :goto_5
    if-eqz v8, :cond_7

    move v8, v14

    goto :goto_6

    :cond_7
    const/16 v8, 0x400

    :goto_6
    or-int/2addr v6, v8

    :cond_8
    or-int/lit16 v6, v6, 0x6000

    const/high16 v8, 0x30000

    and-int/2addr v8, v4

    if-nez v8, :cond_a

    invoke-virtual {v0, v5}, LJ/p;->d(F)Z

    move-result v8

    if-eqz v8, :cond_9

    const/high16 v8, 0x20000

    goto :goto_7

    :cond_9
    const/high16 v8, 0x10000

    :goto_7
    or-int/2addr v6, v8

    :cond_a
    move v15, v6

    const v6, 0x12483

    and-int/2addr v6, v15

    const v8, 0x12482

    if-ne v6, v8, :cond_c

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v6

    if-nez v6, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object/from16 v4, p3

    goto/16 :goto_16

    :cond_c
    :goto_8
    sget-object v13, LV/n;->a:LV/n;

    sget-object v6, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    move-object v12, v6

    check-cast v12, LW1/a;

    sget-object v6, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v6}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v6

    move-object v11, v6

    check-cast v11, LW1/b;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getTrackIds()Ljava/util/List;

    move-result-object v10

    iget-object v6, v2, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v10, v6}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    const/4 v9, 0x0

    if-eqz v6, :cond_d

    iget-boolean v6, v2, LV1/j4;->F:Z

    if-eqz v6, :cond_d

    const/16 v16, 0x1

    goto :goto_9

    :cond_d
    move/from16 v16, v9

    :goto_9
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getPaletteKey()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/ar/music/app/data/ModelsKt;->paletteFor(Ljava/lang/String;)Lcom/ar/music/app/data/Palette;

    move-result-object v17

    invoke-static {v13, v5}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v6

    const/16 v8, 0x1a

    int-to-float v8, v8

    invoke-static {v8}, Lx/e;->a(F)Lx/d;

    move-result-object v8

    invoke-static {v6, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v18

    const v6, 0x2ed3fd11

    invoke-virtual {v0, v6}, LJ/p;->V(I)V

    and-int/lit16 v8, v15, 0x1c00

    if-eq v8, v14, :cond_f

    and-int/lit16 v6, v15, 0x1000

    if-eqz v6, :cond_e

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_e

    goto :goto_a

    :cond_e
    move v6, v9

    goto :goto_b

    :cond_f
    :goto_a
    const/4 v6, 0x1

    :goto_b
    and-int/lit8 v14, v15, 0xe

    if-eq v14, v7, :cond_11

    and-int/lit8 v7, v15, 0x8

    if-eqz v7, :cond_10

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_10

    goto :goto_c

    :cond_10
    move v7, v9

    goto :goto_d

    :cond_11
    :goto_c
    const/4 v7, 0x1

    :goto_d
    or-int/2addr v6, v7

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v14, LJ/l;->a:LJ/W;

    if-nez v6, :cond_12

    if-ne v7, v14, :cond_13

    :cond_12
    new-instance v7, LV1/W;

    const/4 v6, 0x0

    invoke-direct {v7, v3, v1, v6}, LV1/W;-><init>(LV1/S2;Lcom/ar/music/app/data/Artist;I)V

    invoke-virtual {v0, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    move-object/from16 v22, v7

    check-cast v22, LD2/a;

    invoke-virtual {v0, v9}, LJ/p;->q(Z)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v19, 0x0

    const/16 v23, 0x7

    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v6

    const/16 v7, 0x8

    int-to-float v7, v7

    invoke-static {v6, v7}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v6

    sget-object v7, LV/b;->q:LV/g;

    sget-object v9, Lt/i;->c:Lt/c;

    const/16 v1, 0x30

    invoke-static {v9, v7, v0, v1}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v1

    iget v7, v0, LJ/p;->P:I

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v9

    invoke-static {v0, v6}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v6

    sget-object v19, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    iget-boolean v4, v0, LJ/p;->O:Z

    if-eqz v4, :cond_14

    invoke-virtual {v0, v2}, LJ/p;->m(LD2/a;)V

    goto :goto_e

    :cond_14
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_e
    sget-object v4, Lu0/j;->f:Lu0/h;

    invoke-static {v4, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Lu0/j;->e:Lu0/h;

    invoke-static {v1, v0, v9}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v9, Lu0/j;->g:Lu0/h;

    move/from16 v19, v8

    iget-boolean v8, v0, LJ/p;->O:Z

    if-nez v8, :cond_15

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v20, v10

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v8, v10}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_16

    goto :goto_f

    :cond_15
    move-object/from16 v20, v10

    :goto_f
    invoke-static {v7, v0, v7, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    sget-object v7, Lu0/j;->d:Lu0/h;

    invoke-static {v7, v0, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v6, 0x18

    int-to-float v6, v6

    sub-float v6, v5, v6

    invoke-static {v13, v6}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v8

    sget-object v10, LV/b;->d:LV/i;

    const/4 v5, 0x0

    invoke-static {v10, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v5, v0, LJ/p;->P:I

    move-object/from16 v21, v11

    invoke-virtual/range {p5 .. p5}, LJ/p;->n()LJ/n0;

    move-result-object v11

    invoke-static {v0, v8}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v8

    invoke-virtual/range {p5 .. p5}, LJ/p;->Z()V

    move-object/from16 v22, v12

    iget-boolean v12, v0, LJ/p;->O:Z

    if-eqz v12, :cond_17

    invoke-virtual {v0, v2}, LJ/p;->m(LD2/a;)V

    goto :goto_10

    :cond_17
    invoke-virtual/range {p5 .. p5}, LJ/p;->i0()V

    :goto_10
    invoke-static {v4, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v1, v0, v11}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-boolean v1, v0, LJ/p;->O:Z

    if-nez v1, :cond_18

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    :cond_18
    invoke-static {v5, v0, v5, v9}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_19
    invoke-static {v7, v0, v8}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v1, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/b;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getArtStyle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getArtworkUrl()Ljava/lang/String;

    move-result-object v9

    const/16 v4, 0x96

    int-to-float v10, v4

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-static {v13, v6}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v8

    const/16 v4, 0x6000

    move-object v6, v2

    move-object/from16 v7, v17

    move/from16 v5, v19

    const/4 v2, 0x1

    const/4 v12, 0x0

    move-object/from16 p3, v20

    move-object/from16 v31, v21

    move v2, v12

    move-object/from16 v32, v22

    move-object/from16 v12, p5

    move-object v2, v13

    move v13, v4

    invoke-static/range {v6 .. v13}, Lm0/d;->a(Ljava/lang/String;Lcom/ar/music/app/data/Palette;LV/q;Ljava/lang/String;FLjava/lang/String;LJ/p;I)V

    const v4, 0x76aa41e

    invoke-virtual {v0, v4}, LJ/p;->V(I)V

    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1e

    const/16 v4, 0x24

    int-to-float v9, v4

    sget-object v4, LV/b;->l:LV/i;

    invoke-virtual {v1, v2, v4}, Landroidx/compose/foundation/layout/b;->a(LV/q;LV/d;)LV/q;

    move-result-object v1

    const/16 v4, 0xa

    int-to-float v4, v4

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->n(LV/q;F)LV/q;

    move-result-object v8

    const v1, 0x76ab1f1

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    const/16 v1, 0x800

    if-eq v5, v1, :cond_1b

    and-int/lit16 v1, v15, 0x1000

    if-eqz v1, :cond_1a

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1a

    goto :goto_11

    :cond_1a
    move-object/from16 v4, p3

    const/4 v1, 0x0

    goto :goto_12

    :cond_1b
    :goto_11
    move-object/from16 v4, p3

    const/4 v1, 0x1

    :goto_12
    invoke-virtual {v0, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v1, v5

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v1, :cond_1c

    if-ne v5, v14, :cond_1d

    :cond_1c
    new-instance v5, LV1/U;

    const/4 v1, 0x1

    invoke-direct {v5, v3, v4, v1}, LV1/U;-><init>(LV1/S2;Ljava/util/List;I)V

    invoke-virtual {v0, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    move-object v7, v5

    check-cast v7, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v13, 0xc00

    const/16 v14, 0x30

    move/from16 v6, v16

    move-object/from16 v12, p5

    invoke-static/range {v6 .. v14}, Lp3/d;->h(ZLD2/a;LV/q;FZLjava/lang/String;LJ/p;II)V

    :goto_13
    const/4 v1, 0x0

    goto :goto_14

    :cond_1e
    move-object/from16 v4, p3

    goto :goto_13

    :goto_14
    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    const/16 v1, 0xc

    int-to-float v1, v1

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v1

    invoke-static {v0, v1}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Artist;->getName()Ljava/lang/String;

    move-result-object v6

    move-object/from16 v1, v31

    iget-object v7, v1, LW1/b;->j:LD0/J;

    sget-object v12, LI0/y;->j:LI0/y;

    const/16 v5, 0xe

    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v10

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v8, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const-wide/16 v17, 0x0

    const v21, 0xfffff9

    invoke-static/range {v7 .. v21}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v26

    move-object/from16 v5, v32

    iget-wide v8, v5, LW1/a;->b:J

    const/16 v25, 0x0

    const/16 v28, 0x0

    const/4 v7, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x2

    const/16 v22, 0x0

    const/16 v23, 0x1

    const/16 v24, 0x0

    const/16 v29, 0xc30

    const v30, 0xd7fa

    move-object/from16 v27, p5

    invoke-static/range {v6 .. v30}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v6, 0x3

    int-to-float v6, v6

    invoke-static {v2, v6}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v6

    invoke-static {v0, v6}, Lt/b;->b(LJ/p;LV/q;)V

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    const/4 v7, 0x1

    if-ne v4, v7, :cond_1f

    const-string v4, "song"

    goto :goto_15

    :cond_1f
    const-string v4, "songs"

    :goto_15
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, " "

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " \u00b7 Artist"

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    iget-object v1, v1, LW1/b;->k:LD0/J;

    move-object/from16 v26, v1

    const/16 v28, 0x0

    const/4 v7, 0x0

    iget-wide v8, v5, LW1/a;->d:J

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x1

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v29, 0xc00

    const v30, 0xdffa

    move-object/from16 v27, p5

    invoke-static/range {v6 .. v30}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    move-object v4, v2

    :goto_16
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_20

    new-instance v9, LV1/V;

    const/4 v7, 0x1

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v7}, LV1/V;-><init>(Ljava/lang/Object;LV1/j4;LV1/S2;LV/q;FII)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_20
    return-void
.end method

.method public static final c(Ljava/lang/String;LV/q;LJ/p;I)V
    .locals 31

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v9, p2

    move/from16 v4, p3

    const v2, 0x6edc149e

    invoke-virtual {v9, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v4, 0x6

    const/4 v3, 0x4

    if-nez v2, :cond_1

    invoke-virtual {v9, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v4

    goto :goto_1

    :cond_1
    move v2, v4

    :goto_1
    and-int/lit8 v5, v4, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v9, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v2, v5

    :cond_3
    and-int/lit8 v2, v2, 0x13

    const/16 v5, 0x12

    if-ne v2, v5, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move-object v2, v9

    goto/16 :goto_5

    :cond_5
    :goto_3
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v2, Lx/e;->a:Lx/d;

    invoke-static {v1, v2}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v5

    sget-wide v6, Lc0/u;->b:J

    const v8, 0x3ee66666    # 0.45f

    invoke-static {v8, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v6

    sget-object v8, Lc0/p;->a:LI0/E;

    invoke-static {v5, v6, v7, v8}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v5

    const/4 v15, 0x1

    int-to-float v6, v15

    sget-wide v13, Lc0/u;->d:J

    const/high16 v7, 0x3e800000    # 0.25f

    invoke-static {v7, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v7

    invoke-static {v5, v6, v7, v8, v2}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    const/16 v5, 0x8

    int-to-float v5, v5

    int-to-float v3, v3

    invoke-static {v2, v5, v3}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->d:LV/i;

    const/4 v5, 0x0

    invoke-static {v3, v5}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v5, v9, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v6

    invoke-static {v9, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v7, Lu0/k;->c:Lu0/j;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v8, v9, LJ/p;->O:Z

    if-eqz v8, :cond_6

    invoke-virtual {v9, v7}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v7, Lu0/j;->f:Lu0/h;

    invoke-static {v7, v9, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v9, v6}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v6, v9, LJ/p;->O:Z

    if-nez v6, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_8

    :cond_7
    invoke-static {v5, v9, v5, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v9, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "toUpperCase(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LW1/b;

    iget-object v3, v3, LW1/b;->e:LD0/J;

    const/16 v5, 0x9

    invoke-static {v5}, Lp3/l;->M(I)J

    move-result-wide v19

    const-wide v5, 0x3ff3333333333333L    # 1.2

    invoke-static {v5, v6}, Lp3/l;->L(D)J

    move-result-wide v24

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff7d

    move-object/from16 v16, v3

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v22

    sget-object v23, LI0/y;->j:LI0/y;

    const/16 v21, 0x0

    const v24, 0x30180

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v5, 0x0

    move-wide/from16 v27, v13

    move-object v13, v5

    const/4 v14, 0x0

    const-wide/16 v16, 0x0

    move v5, v15

    move-wide/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v25, 0x0

    const v26, 0xffda

    move-wide/from16 v4, v27

    move-object/from16 v9, v23

    move-object/from16 v23, p2

    invoke-static/range {v2 .. v26}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v2, p2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LJ/p;->q(Z)V

    :goto_5
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v2

    if-eqz v2, :cond_9

    new-instance v3, LV1/T;

    const/4 v4, 0x0

    move/from16 v5, p3

    invoke-direct {v3, v0, v1, v5, v4}, LV1/T;-><init>(Ljava/lang/String;LV/q;II)V

    iput-object v3, v2, LJ/s0;->d:LD2/e;

    :cond_9
    return-void
.end method

.method public static final d(Landroid/content/Context;)LP0/d;
    .locals 3

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    new-instance v1, LP0/d;

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    invoke-static {v0}, LQ0/b;->a(F)LQ0/a;

    move-result-object v2

    if-nez v2, :cond_0

    new-instance v2, LP0/l;

    invoke-direct {v2, v0}, LP0/l;-><init>(F)V

    :cond_0
    invoke-direct {v1, p0, v0, v2}, LP0/d;-><init>(FFLQ0/a;)V

    return-object v1
.end method

.method public static final e(LC/n;LV/d;LR/a;LJ/p;I)V
    .locals 11

    const v0, 0x1c5fd74b

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_2

    and-int/lit8 v0, p4, 0x8

    if-nez v0, :cond_0

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p3, p0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    move v0, v1

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, p4

    goto :goto_2

    :cond_2
    move v0, p4

    :goto_2
    and-int/lit8 v2, p4, 0x30

    const/16 v3, 0x20

    if-nez v2, :cond_4

    invoke-virtual {p3, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    move v2, v3

    goto :goto_3

    :cond_3
    const/16 v2, 0x10

    :goto_3
    or-int/2addr v0, v2

    :cond_4
    and-int/lit16 v2, p4, 0x180

    if-nez v2, :cond_6

    invoke-virtual {p3, p2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    const/16 v2, 0x100

    goto :goto_4

    :cond_5
    const/16 v2, 0x80

    :goto_4
    or-int/2addr v0, v2

    :cond_6
    and-int/lit16 v2, v0, 0x93

    const/16 v4, 0x92

    if-ne v2, v4, :cond_8

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_5

    :cond_7
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_7

    :cond_8
    :goto_5
    and-int/lit8 v2, v0, 0x70

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v2, v3, :cond_9

    move v2, v5

    goto :goto_6

    :cond_9
    move v2, v4

    :goto_6
    and-int/lit8 v3, v0, 0xe

    if-eq v3, v1, :cond_a

    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_b

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    :cond_a
    move v4, v5

    :cond_b
    or-int v1, v2, v4

    invoke-virtual {p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_c

    sget-object v1, LJ/l;->a:LJ/W;

    if-ne v2, v1, :cond_d

    :cond_c
    new-instance v2, LC/m;

    invoke-direct {v2, p1, p0}, LC/m;-><init>(LV/d;LC/n;)V

    invoke-virtual {p3, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object v3, v2

    check-cast v3, LC/m;

    new-instance v1, LS0/x;

    const/4 v7, 0x1

    const/4 v9, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v8, 0x1

    const/4 v10, 0x0

    move-object v4, v1

    invoke-direct/range {v4 .. v10}, LS0/x;-><init>(ZZZIZZ)V

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit16 v8, v0, 0x180

    const/4 v9, 0x2

    const/4 v4, 0x0

    move-object v5, v1

    move-object v6, p2

    move-object v7, p3

    invoke-static/range {v3 .. v9}, LS0/k;->a(LS0/w;LD2/a;LS0/x;LR/a;LJ/p;II)V

    :goto_7
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_e

    new-instance v6, LC/a;

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LC/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lq2/e;II)V

    iput-object v6, p3, LJ/s0;->d:LD2/e;

    :cond_e
    return-void
.end method

.method public static final f(II)J
    .locals 4

    int-to-long v0, p0

    const/16 p0, 0x20

    shl-long/2addr v0, p0

    int-to-long p0, p1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLD2/a;LD2/a;ZZLJ/p;III)V
    .locals 27

    move-object/from16 v13, p0

    move-object/from16 v14, p1

    move-object/from16 v15, p2

    move-object/from16 v12, p3

    move/from16 v11, p8

    move-object/from16 v10, p9

    move-object/from16 v9, p13

    move/from16 v8, p14

    const-string v0, "title"

    invoke-static {v0, v13}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "subtitle"

    invoke-static {v0, v14}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "artStyle"

    invoke-static {v0, v15}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "paletteKey"

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x3c465b69

    invoke-virtual {v9, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v8, 0x6

    const/4 v2, 0x4

    if-nez v0, :cond_1

    invoke-virtual {v9, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v8

    goto :goto_1

    :cond_1
    move v0, v8

    :goto_1
    and-int/lit8 v3, v8, 0x30

    const/16 v4, 0x20

    const/16 v5, 0x10

    if-nez v3, :cond_3

    invoke-virtual {v9, v14}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    move v3, v4

    goto :goto_2

    :cond_2
    move v3, v5

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    and-int/lit16 v3, v8, 0x180

    if-nez v3, :cond_5

    invoke-virtual {v9, v15}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v0, v3

    :cond_5
    and-int/lit16 v3, v8, 0xc00

    if-nez v3, :cond_7

    invoke-virtual {v9, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x800

    goto :goto_4

    :cond_6
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v0, v3

    :cond_7
    and-int/lit8 v3, p16, 0x10

    if-eqz v3, :cond_9

    or-int/lit16 v0, v0, 0x6000

    :cond_8
    move-object/from16 v6, p4

    goto :goto_6

    :cond_9
    and-int/lit16 v6, v8, 0x6000

    if-nez v6, :cond_8

    move-object/from16 v6, p4

    invoke-virtual {v9, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_a

    const/16 v7, 0x4000

    goto :goto_5

    :cond_a
    const/16 v7, 0x2000

    :goto_5
    or-int/2addr v0, v7

    :goto_6
    and-int/lit8 v7, p16, 0x20

    const/high16 v16, 0x30000

    if-eqz v7, :cond_b

    or-int v0, v0, v16

    move-object/from16 v1, p5

    goto :goto_8

    :cond_b
    and-int v16, v8, v16

    move-object/from16 v1, p5

    if-nez v16, :cond_d

    invoke-virtual {v9, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_c

    const/high16 v17, 0x20000

    goto :goto_7

    :cond_c
    const/high16 v17, 0x10000

    :goto_7
    or-int v0, v0, v17

    :cond_d
    :goto_8
    const/high16 v17, 0x180000

    and-int v17, v8, v17

    move-object/from16 v6, p6

    if-nez v17, :cond_f

    invoke-virtual {v9, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_e

    const/high16 v17, 0x100000

    goto :goto_9

    :cond_e
    const/high16 v17, 0x80000

    :goto_9
    or-int v0, v0, v17

    :cond_f
    const/high16 v17, 0xc00000

    and-int v17, v8, v17

    move-object/from16 v6, p7

    if-nez v17, :cond_11

    invoke-virtual {v9, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_10

    const/high16 v17, 0x800000

    goto :goto_a

    :cond_10
    const/high16 v17, 0x400000

    :goto_a
    or-int v0, v0, v17

    :cond_11
    const/high16 v17, 0x6000000

    and-int v17, v8, v17

    if-nez v17, :cond_13

    invoke-virtual {v9, v11}, LJ/p;->d(F)Z

    move-result v17

    if-eqz v17, :cond_12

    const/high16 v17, 0x4000000

    goto :goto_b

    :cond_12
    const/high16 v17, 0x2000000

    :goto_b
    or-int v0, v0, v17

    :cond_13
    const/high16 v17, 0x30000000

    and-int v17, v8, v17

    if-nez v17, :cond_15

    invoke-virtual {v9, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_14

    const/high16 v17, 0x20000000

    goto :goto_c

    :cond_14
    const/high16 v17, 0x10000000

    :goto_c
    or-int v0, v0, v17

    :cond_15
    and-int/lit8 v17, p15, 0x6

    move-object/from16 v6, p10

    if-nez v17, :cond_17

    invoke-virtual {v9, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_16

    move/from16 v16, v2

    goto :goto_d

    :cond_16
    const/16 v16, 0x2

    :goto_d
    or-int v2, p15, v16

    goto :goto_e

    :cond_17
    move/from16 v2, p15

    :goto_e
    and-int/lit8 v16, p15, 0x30

    move/from16 v6, p11

    if-nez v16, :cond_19

    invoke-virtual {v9, v6}, LJ/p;->h(Z)Z

    move-result v16

    if-eqz v16, :cond_18

    goto :goto_f

    :cond_18
    move v4, v5

    :goto_f
    or-int/2addr v2, v4

    :cond_19
    or-int/lit16 v2, v2, 0x180

    const v4, 0x12492493

    and-int/2addr v0, v4

    const v4, 0x12492492

    if-ne v0, v4, :cond_1b

    and-int/lit16 v0, v2, 0x93

    const/16 v2, 0x92

    if-ne v0, v2, :cond_1b

    invoke-virtual/range {p13 .. p13}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_1a

    goto :goto_10

    :cond_1a
    invoke-virtual/range {p13 .. p13}, LJ/p;->Q()V

    move-object/from16 v5, p4

    move/from16 v20, p12

    move-object v6, v1

    goto/16 :goto_13

    :cond_1b
    :goto_10
    sget-object v0, LV/n;->a:LV/n;

    if-eqz v3, :cond_1c

    move-object v5, v0

    goto :goto_11

    :cond_1c
    move-object/from16 v5, p4

    :goto_11
    if-eqz v7, :cond_1d

    const/4 v1, 0x0

    :cond_1d
    move-object/from16 v16, v1

    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v17, v1

    check-cast v17, LW1/b;

    invoke-static/range {p3 .. p3}, Lcom/ar/music/app/data/ModelsKt;->paletteFor(Ljava/lang/String;)Lcom/ar/music/app/data/Palette;

    move-result-object v18

    invoke-static {v5, v11}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v4

    if-eqz v10, :cond_1e

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v1, 0x0

    const/16 v19, 0x7

    move-object/from16 v20, v4

    move-object/from16 v4, p9

    move-object/from16 v21, v5

    move/from16 v5, v19

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v0

    move-object/from16 v1, v20

    goto :goto_12

    :cond_1e
    move-object/from16 v21, v5

    move-object v1, v4

    :goto_12
    invoke-interface {v1, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object v19

    const/16 v0, 0x1a

    int-to-float v5, v0

    const/16 v0, 0xa

    int-to-float v0, v0

    new-instance v4, Lt/Z;

    invoke-direct {v4, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/4 v0, 0x7

    int-to-float v3, v0

    new-instance v2, LV1/Y;

    const/16 v20, 0x0

    move-object v0, v2

    move-object/from16 v1, v17

    move-object/from16 v22, v2

    move-object v2, v7

    move/from16 v17, v3

    move-object/from16 v3, p0

    move-object/from16 v23, v4

    move-object/from16 v4, p1

    move/from16 v24, v5

    move-object/from16 v5, p7

    move/from16 v6, v20

    move-object/from16 v7, p2

    move-object/from16 v8, v18

    move-object/from16 v9, v16

    move-object/from16 v10, p6

    move-object/from16 v11, p10

    move/from16 v12, p11

    invoke-direct/range {v0 .. v12}, LV1/Y;-><init>(LW1/b;LW1/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/ar/music/app/data/Palette;Ljava/lang/String;Ljava/lang/String;LD2/a;Z)V

    const v0, -0x119d3206

    move-object/from16 v9, p13

    move-object/from16 v1, v22

    invoke-static {v0, v1, v9}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v8, 0x10

    const/4 v4, 0x0

    const v7, 0x30db0

    move-object/from16 v0, v19

    move/from16 v1, v24

    move-object/from16 v2, v23

    move/from16 v3, v17

    move-object/from16 v6, p13

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    move-object/from16 v6, v16

    move-object/from16 v5, v21

    :goto_13
    invoke-virtual/range {p13 .. p13}, LJ/p;->u()LJ/s0;

    move-result-object v12

    if-eqz v12, :cond_1f

    new-instance v11, LV1/S;

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object v15, v11

    move-object/from16 v11, p10

    move-object v14, v12

    move/from16 v12, p11

    move/from16 v13, v20

    move-object/from16 v25, v14

    move/from16 v14, p14

    move-object/from16 v26, v15

    move/from16 v15, p15

    move/from16 v16, p16

    invoke-direct/range {v0 .. v16}, LV1/S;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLD2/a;LD2/a;ZZIII)V

    move-object/from16 v0, v25

    move-object/from16 v1, v26

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_1f
    return-void
.end method

.method public static final h(ZLD2/a;LV/q;FZLjava/lang/String;LJ/p;II)V
    .locals 18

    move/from16 v1, p0

    move-object/from16 v8, p1

    move-object/from16 v0, p6

    move/from16 v15, p7

    const-string v2, "onClick"

    invoke-static {v2, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v2, 0x66cfee88

    invoke-virtual {v0, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v15, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v15

    goto :goto_1

    :cond_1
    move v2, v15

    :goto_1
    and-int/lit8 v3, v15, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v0, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_3
    and-int/lit8 v3, p8, 0x4

    if-eqz v3, :cond_5

    or-int/lit16 v2, v2, 0x180

    :cond_4
    move-object/from16 v4, p2

    goto :goto_4

    :cond_5
    and-int/lit16 v4, v15, 0x180

    if-nez v4, :cond_4

    move-object/from16 v4, p2

    invoke-virtual {v0, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    const/16 v5, 0x100

    goto :goto_3

    :cond_6
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v2, v5

    :goto_4
    and-int/lit8 v5, p8, 0x8

    if-eqz v5, :cond_8

    or-int/lit16 v2, v2, 0xc00

    :cond_7
    move/from16 v6, p3

    goto :goto_6

    :cond_8
    and-int/lit16 v6, v15, 0xc00

    if-nez v6, :cond_7

    move/from16 v6, p3

    invoke-virtual {v0, v6}, LJ/p;->d(F)Z

    move-result v7

    if-eqz v7, :cond_9

    const/16 v7, 0x800

    goto :goto_5

    :cond_9
    const/16 v7, 0x400

    :goto_5
    or-int/2addr v2, v7

    :goto_6
    or-int/lit16 v7, v2, 0x6000

    and-int/lit8 v9, p8, 0x20

    if-eqz v9, :cond_b

    const v7, 0x36000

    or-int/2addr v7, v2

    :cond_a
    move-object/from16 v2, p5

    :goto_7
    move v10, v7

    goto :goto_9

    :cond_b
    const/high16 v2, 0x30000

    and-int/2addr v2, v15

    if-nez v2, :cond_a

    move-object/from16 v2, p5

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_c

    const/high16 v10, 0x20000

    goto :goto_8

    :cond_c
    const/high16 v10, 0x10000

    :goto_8
    or-int/2addr v7, v10

    goto :goto_7

    :goto_9
    const v7, 0x12493

    and-int/2addr v7, v10

    const v11, 0x12492

    if-ne v7, v11, :cond_e

    invoke-virtual/range {p6 .. p6}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_d

    goto :goto_a

    :cond_d
    invoke-virtual/range {p6 .. p6}, LJ/p;->Q()V

    move/from16 v5, p4

    move-object v3, v4

    move v4, v6

    move-object v6, v2

    goto/16 :goto_10

    :cond_e
    :goto_a
    sget-object v11, LV/n;->a:LV/n;

    if-eqz v3, :cond_f

    move-object v14, v11

    goto :goto_b

    :cond_f
    move-object v14, v4

    :goto_b
    if-eqz v5, :cond_10

    const/16 v3, 0x28

    int-to-float v3, v3

    move v12, v3

    goto :goto_c

    :cond_10
    move v12, v6

    :goto_c
    if-eqz v9, :cond_11

    const/4 v2, 0x0

    :cond_11
    move-object/from16 v16, v2

    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    invoke-static {v14, v12}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v3

    const/4 v4, 0x6

    int-to-float v4, v4

    sget-object v5, Lx/e;->a:Lx/d;

    const/16 v6, 0x18

    invoke-static {v3, v4, v5, v6}, La/a;->z0(LV/q;FLx/d;I)LV/q;

    move-result-object v3

    invoke-static {v3, v5}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v3

    iget-wide v6, v2, LW1/a;->h:J

    sget-object v2, Lc0/p;->a:LI0/E;

    invoke-static {v3, v6, v7, v2}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v2

    const/4 v13, 0x1

    int-to-float v3, v13

    sget-wide v6, Lc0/u;->d:J

    const v4, 0x3e99999a    # 0.3f

    move-object/from16 p2, v14

    invoke-static {v4, v6, v7}, Lc0/u;->c(FJ)J

    move-result-wide v13

    invoke-static {v2, v3, v13, v14, v5}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v3, 0x0

    const/4 v9, 0x7

    move-wide v13, v6

    move-object/from16 v6, p1

    move v7, v9

    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->h:LV/i;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v4, v0, LJ/p;->P:I

    invoke-virtual/range {p6 .. p6}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p6 .. p6}, LJ/p;->Z()V

    iget-boolean v7, v0, LJ/p;->O:Z

    if-eqz v7, :cond_12

    invoke-virtual {v0, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_d

    :cond_12
    invoke-virtual/range {p6 .. p6}, LJ/p;->i0()V

    :goto_d
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v0, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v0, LJ/p;->O:Z

    if-nez v5, :cond_13

    invoke-virtual/range {p6 .. p6}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_14

    :cond_13
    invoke-static {v4, v0, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_14
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-eqz v1, :cond_15

    invoke-static {}, Lp3/d;->F()Li0/f;

    move-result-object v2

    :goto_e
    move-object v9, v2

    goto :goto_f

    :cond_15
    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v2

    goto :goto_e

    :goto_f
    const v2, 0x3f051eb8    # 0.52f

    mul-float/2addr v2, v12

    invoke-static {v11, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v11

    shr-int/lit8 v2, v10, 0xc

    and-int/lit8 v2, v2, 0x70

    move-object/from16 v10, v16

    move v3, v12

    const/4 v4, 0x1

    move-wide v12, v13

    move-object/from16 v5, p2

    move-object/from16 v14, p6

    move v15, v2

    invoke-static/range {v9 .. v15}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    move-object/from16 v6, v16

    move/from16 v17, v4

    move v4, v3

    move-object v3, v5

    move/from16 v5, v17

    :goto_10
    invoke-virtual/range {p6 .. p6}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_16

    new-instance v10, LV1/X;

    move-object v0, v10

    move/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v7, p7

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LV1/X;-><init>(ZLD2/a;LV/q;FZLjava/lang/String;II)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_16
    return-void
.end method

.method public static final i(Lcom/ar/music/app/data/UserPlaylist;LV1/j4;LV1/S2;LV/q;FLJ/p;I)V
    .locals 25

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v0, p5

    move/from16 v15, p6

    const-string v4, "playlist"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "state"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "vm"

    invoke-static {v4, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v4, -0x50824f8d

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v15, 0x6

    if-nez v4, :cond_2

    and-int/lit8 v4, v15, 0x8

    if-nez v4, :cond_0

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_0

    :cond_0
    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_1

    :cond_1
    const/4 v4, 0x2

    :goto_1
    or-int/2addr v4, v15

    goto :goto_2

    :cond_2
    move v4, v15

    :goto_2
    and-int/lit8 v6, v15, 0x30

    if-nez v6, :cond_5

    and-int/lit8 v6, v15, 0x40

    if-nez v6, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_3

    :cond_3
    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    :goto_3
    if-eqz v6, :cond_4

    const/16 v6, 0x20

    goto :goto_4

    :cond_4
    const/16 v6, 0x10

    :goto_4
    or-int/2addr v4, v6

    :cond_5
    and-int/lit16 v6, v15, 0x180

    const/16 v7, 0x100

    if-nez v6, :cond_8

    and-int/lit16 v6, v15, 0x200

    if-nez v6, :cond_6

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_5

    :cond_6
    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    :goto_5
    if-eqz v6, :cond_7

    move v6, v7

    goto :goto_6

    :cond_7
    const/16 v6, 0x80

    :goto_6
    or-int/2addr v4, v6

    :cond_8
    or-int/lit16 v4, v4, 0xc00

    and-int/lit16 v6, v15, 0x6000

    move/from16 v14, p4

    if-nez v6, :cond_a

    invoke-virtual {v0, v14}, LJ/p;->d(F)Z

    move-result v6

    if-eqz v6, :cond_9

    const/16 v6, 0x4000

    goto :goto_7

    :cond_9
    const/16 v6, 0x2000

    :goto_7
    or-int/2addr v4, v6

    :cond_a
    and-int/lit16 v6, v4, 0x2493

    const/16 v8, 0x2492

    if-ne v6, v8, :cond_c

    invoke-virtual/range {p5 .. p5}, LJ/p;->C()Z

    move-result v6

    if-nez v6, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual/range {p5 .. p5}, LJ/p;->Q()V

    move-object/from16 v4, p3

    goto/16 :goto_12

    :cond_c
    :goto_8
    sget-object v21, LV/n;->a:LV/n;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v6

    iget-object v8, v2, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v6, v8}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v8

    const/4 v10, 0x1

    if-eqz v8, :cond_d

    iget-boolean v8, v2, LV1/j4;->F:Z

    if-eqz v8, :cond_d

    move/from16 v17, v10

    goto :goto_9

    :cond_d
    const/16 v17, 0x0

    :goto_9
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getDescription()Ljava/lang/String;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getArtStyle()Ljava/lang/String;

    move-result-object v12

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getPaletteKey()Ljava/lang/String;

    move-result-object v13

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v16

    invoke-interface/range {v16 .. v16}, Ljava/util/List;->size()I

    move-result v5

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v16

    invoke-interface/range {v16 .. v16}, Ljava/util/List;->size()I

    move-result v9

    if-ne v9, v10, :cond_e

    const-string v9, "track"

    goto :goto_a

    :cond_e
    const-string v9, "tracks"

    :goto_a
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " "

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v22

    const v5, 0x23f90322

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    sget-object v9, LJ/l;->a:LJ/W;

    if-nez v5, :cond_13

    const v5, 0x23f9061e    # 2.6999225E-17f

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    and-int/lit16 v5, v4, 0x380

    if-eq v5, v7, :cond_10

    and-int/lit16 v5, v4, 0x200

    if-eqz v5, :cond_f

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_f

    goto :goto_b

    :cond_f
    const/4 v5, 0x0

    goto :goto_c

    :cond_10
    :goto_b
    const/4 v5, 0x1

    :goto_c
    invoke-virtual {v0, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v5, v10

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v5, :cond_11

    if-ne v10, v9, :cond_12

    :cond_11
    new-instance v10, LV1/U;

    const/4 v5, 0x2

    invoke-direct {v10, v3, v6, v5}, LV1/U;-><init>(LV1/S2;Ljava/util/List;I)V

    invoke-virtual {v0, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_12
    check-cast v10, LD2/a;

    const/4 v5, 0x0

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    move-object/from16 v23, v10

    goto :goto_d

    :cond_13
    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 v23, v6

    :goto_d
    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    const v5, 0x23f8fae4

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    and-int/lit16 v5, v4, 0x380

    if-eq v5, v7, :cond_15

    and-int/lit16 v5, v4, 0x200

    if-eqz v5, :cond_14

    invoke-virtual {v0, v3}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    goto :goto_e

    :cond_14
    const/4 v5, 0x0

    goto :goto_f

    :cond_15
    :goto_e
    const/4 v5, 0x1

    :goto_f
    and-int/lit8 v6, v4, 0xe

    const/4 v7, 0x4

    if-eq v6, v7, :cond_17

    and-int/lit8 v6, v4, 0x8

    if-eqz v6, :cond_16

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_16

    goto :goto_10

    :cond_16
    const/4 v10, 0x0

    goto :goto_11

    :cond_17
    :goto_10
    const/4 v10, 0x1

    :goto_11
    or-int/2addr v5, v10

    invoke-virtual/range {p5 .. p5}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_18

    if-ne v6, v9, :cond_19

    :cond_18
    new-instance v6, LV1/r;

    const/4 v5, 0x1

    invoke-direct {v6, v3, v1, v5}, LV1/r;-><init>(LV1/S2;Lcom/ar/music/app/data/UserPlaylist;I)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    move-object/from16 v24, v6

    check-cast v24, LD2/a;

    const/4 v5, 0x0

    invoke-virtual {v0, v5}, LJ/p;->q(Z)V

    shl-int/lit8 v5, v4, 0x3

    const v6, 0xe000

    and-int/2addr v5, v6

    const/high16 v6, 0x180000

    or-int/2addr v5, v6

    shl-int/lit8 v4, v4, 0xc

    const/high16 v6, 0xe000000

    and-int/2addr v4, v6

    or-int v18, v5, v4

    const-string v10, "YOURS"

    const/16 v16, 0x0

    const/4 v9, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x1020

    move-object v4, v8

    move-object v5, v11

    move-object v6, v12

    move-object v7, v13

    move-object/from16 v8, v21

    move-object/from16 v11, v22

    move/from16 v12, p4

    move-object/from16 v13, v24

    move-object/from16 v14, v23

    move/from16 v15, v17

    move-object/from16 v17, p5

    invoke-static/range {v4 .. v20}, Lp3/d;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LV/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLD2/a;LD2/a;ZZLJ/p;III)V

    move-object/from16 v4, v21

    :goto_12
    invoke-virtual/range {p5 .. p5}, LJ/p;->u()LJ/s0;

    move-result-object v8

    if-eqz v8, :cond_1a

    new-instance v9, LV1/V;

    const/4 v7, 0x2

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v7}, LV1/V;-><init>(Ljava/lang/Object;LV1/j4;LV1/S2;LV/q;FII)V

    iput-object v9, v8, LJ/s0;->d:LD2/e;

    :cond_1a
    return-void
.end method

.method public static final j(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJLJ/p;II)V
    .locals 35

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v0, p7

    move/from16 v15, p8

    const-string v4, "vm"

    invoke-static {v4, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v4, 0x9eddd81

    invoke-virtual {v0, v4}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v4, v15, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v0, v1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v15

    goto :goto_1

    :cond_1
    move v4, v15

    :goto_1
    and-int/lit8 v5, v15, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v0, v2}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit16 v5, v15, 0x180

    if-nez v5, :cond_5

    invoke-virtual {v0, v3}, LJ/p;->d(F)Z

    move-result v5

    if-eqz v5, :cond_4

    const/16 v5, 0x100

    goto :goto_3

    :cond_4
    const/16 v5, 0x80

    :goto_3
    or-int/2addr v4, v5

    :cond_5
    and-int/lit8 v5, p9, 0x8

    if-eqz v5, :cond_7

    or-int/lit16 v4, v4, 0xc00

    :cond_6
    move-object/from16 v6, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v6, v15, 0xc00

    if-nez v6, :cond_6

    move-object/from16 v6, p3

    invoke-virtual {v0, v6}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x800

    goto :goto_4

    :cond_8
    const/16 v7, 0x400

    :goto_4
    or-int/2addr v4, v7

    :goto_5
    and-int/lit8 v7, p9, 0x10

    if-eqz v7, :cond_a

    or-int/lit16 v4, v4, 0x6000

    :cond_9
    move/from16 v8, p4

    goto :goto_7

    :cond_a
    and-int/lit16 v8, v15, 0x6000

    if-nez v8, :cond_9

    move/from16 v8, p4

    invoke-virtual {v0, v8}, LJ/p;->h(Z)Z

    move-result v9

    if-eqz v9, :cond_b

    const/16 v9, 0x4000

    goto :goto_6

    :cond_b
    const/16 v9, 0x2000

    :goto_6
    or-int/2addr v4, v9

    :goto_7
    const/high16 v9, 0x30000

    and-int/2addr v9, v15

    move-wide/from16 v13, p5

    if-nez v9, :cond_d

    invoke-virtual {v0, v13, v14}, LJ/p;->f(J)Z

    move-result v9

    if-eqz v9, :cond_c

    const/high16 v9, 0x20000

    goto :goto_8

    :cond_c
    const/high16 v9, 0x10000

    :goto_8
    or-int/2addr v4, v9

    :cond_d
    const v9, 0x12493

    and-int/2addr v4, v9

    const v9, 0x12492

    if-ne v4, v9, :cond_f

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v4

    if-nez v4, :cond_e

    goto :goto_9

    :cond_e
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    move-object v4, v6

    move v5, v8

    goto/16 :goto_12

    :cond_f
    :goto_9
    invoke-virtual/range {p7 .. p7}, LJ/p;->S()V

    and-int/lit8 v4, v15, 0x1

    sget-object v9, LV/n;->a:LV/n;

    if-eqz v4, :cond_12

    invoke-virtual/range {p7 .. p7}, LJ/p;->A()Z

    move-result v4

    if-eqz v4, :cond_10

    goto :goto_b

    :cond_10
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    :cond_11
    :goto_a
    move-object v11, v6

    move/from16 v31, v8

    goto :goto_c

    :cond_12
    :goto_b
    if-eqz v5, :cond_13

    move-object v6, v9

    :cond_13
    if-eqz v7, :cond_11

    const/4 v8, 0x1

    goto :goto_a

    :goto_c
    invoke-virtual/range {p7 .. p7}, LJ/p;->r()V

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/b;

    if-eqz v1, :cond_14

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getThemeKey()Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_15

    :cond_14
    const-string v5, "ember"

    :cond_15
    invoke-static {v5}, Lcom/ar/music/app/data/ProfileKt;->profileTheme(Ljava/lang/String;)Lcom/ar/music/app/data/ProfileTheme;

    move-result-object v5

    if-nez v1, :cond_16

    const-string v6, ""

    goto :goto_d

    :cond_16
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getUsername()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/ar/music/app/data/ProfileKt;->profileInitials(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    :goto_d
    const/16 v32, 0x0

    if-eqz v1, :cond_18

    if-eqz v31, :cond_17

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getShowProfilePicture()Z

    move-result v7

    if-eqz v7, :cond_18

    :cond_17
    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getAvatarFile()Ljava/lang/String;

    move-result-object v7

    iget-object v8, v2, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    invoke-virtual {v8, v7}, Lcom/ar/music/app/data/ProfileRepository;->avatarFile(Ljava/lang/String;)Ljava/io/File;

    move-result-object v7

    move-object v10, v7

    goto :goto_e

    :cond_18
    move-object/from16 v10, v32

    :goto_e
    invoke-static {v11, v3}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v7

    sget-object v8, Lx/e;->a:Lx/d;

    invoke-static {v7, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    invoke-virtual {v5}, Lcom/ar/music/app/data/ProfileTheme;->getC1()J

    move-result-wide v16

    invoke-static/range {v16 .. v17}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v14, Lc0/u;

    invoke-direct {v14, v12, v13}, Lc0/u;-><init>(J)V

    invoke-virtual {v5}, Lcom/ar/music/app/data/ProfileTheme;->getC2()J

    move-result-wide v12

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v2, Lc0/u;

    invoke-direct {v2, v12, v13}, Lc0/u;-><init>(J)V

    invoke-virtual {v5}, Lcom/ar/music/app/data/ProfileTheme;->getC3()J

    move-result-wide v12

    invoke-static {v12, v13}, Lc0/p;->d(J)J

    move-result-wide v12

    new-instance v5, Lc0/u;

    invoke-direct {v5, v12, v13}, Lc0/u;-><init>(J)V

    filled-new-array {v14, v2, v5}, [Lc0/u;

    move-result-object v2

    invoke-static {v2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v17

    new-instance v2, Lc0/C;

    const-wide/16 v19, 0x0

    const/16 v23, 0x0

    const/16 v18, 0x0

    const-wide v21, 0x7f8000007f800000L    # 1.404448428688076E306

    move-object/from16 v16, v2

    invoke-direct/range {v16 .. v23}, Lc0/C;-><init>(Ljava/util/List;Ljava/util/ArrayList;JJI)V

    invoke-static {v7, v2}, Landroidx/compose/foundation/a;->a(LV/q;Lc0/N;)LV/q;

    move-result-object v2

    const/4 v12, 0x1

    int-to-float v5, v12

    sget-wide v13, Lc0/u;->d:J

    const v7, 0x3e8f5c29    # 0.28f

    move-object/from16 p4, v10

    move-object/from16 p3, v11

    invoke-static {v7, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v10

    invoke-static {v2, v5, v10, v11, v8}, Ld1/S;->d(LV/q;FJLx/d;)LV/q;

    move-result-object v2

    sget-object v5, LV/b;->h:LV/i;

    const/4 v11, 0x0

    invoke-static {v5, v11}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v5

    iget v7, v0, LJ/p;->P:I

    invoke-virtual/range {p7 .. p7}, LJ/p;->n()LJ/n0;

    move-result-object v10

    invoke-static {v0, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p7 .. p7}, LJ/p;->Z()V

    iget-boolean v11, v0, LJ/p;->O:Z

    if-eqz v11, :cond_19

    invoke-virtual {v0, v12}, LJ/p;->m(LD2/a;)V

    goto :goto_f

    :cond_19
    invoke-virtual/range {p7 .. p7}, LJ/p;->i0()V

    :goto_f
    sget-object v11, Lu0/j;->f:Lu0/h;

    invoke-static {v11, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v0, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v10, v0, LJ/p;->O:Z

    if-nez v10, :cond_1a

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_1b

    :cond_1a
    invoke-static {v7, v0, v7, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_1b
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v0, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    if-nez v1, :cond_1c

    const v2, -0x7dd9927a

    invoke-virtual {v0, v2}, LJ/p;->V(I)V

    invoke-static {}, LE1/b;->P()Li0/f;

    move-result-object v4

    const v2, 0x3f666666    # 0.9f

    invoke-static {v2, v13, v14}, Lc0/u;->c(FJ)J

    move-result-wide v10

    const v2, 0x3eeb851f    # 0.46f

    mul-float/2addr v2, v3

    invoke-static {v9, v2}, Landroidx/compose/foundation/layout/a;->t(LV/q;F)LV/q;

    move-result-object v6

    const/16 v2, 0xc30

    const/4 v5, 0x0

    move-object v12, v8

    move-wide v7, v10

    move-object/from16 v9, p7

    move-object/from16 v11, p4

    move v10, v2

    invoke-static/range {v4 .. v10}, LG/n;->a(Li0/f;Ljava/lang/String;LV/q;JLJ/p;I)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LJ/p;->q(Z)V

    move v4, v2

    move-object/from16 v34, v11

    move-object/from16 v33, v12

    move-object/from16 v2, p3

    goto :goto_10

    :cond_1c
    move-object/from16 v11, p4

    move-object v12, v8

    const/4 v2, 0x0

    const v5, -0x7dd7852c

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    iget-object v4, v4, LW1/b;->e:LD0/J;

    const-wide v7, 0x3fd999999999999aL    # 0.4

    invoke-static {v7, v8}, Lp3/l;->L(D)J

    move-result-wide v24

    sget-object v21, LI0/y;->k:LI0/y;

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v26, 0x0

    const v30, 0xffff79

    move-object/from16 v16, v4

    move-wide/from16 v19, p5

    invoke-static/range {v16 .. v30}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v24

    const/16 v23, 0x0

    const/16 v26, 0x180

    const/4 v5, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x0

    move-object/from16 v2, p3

    move-object v7, v11

    move-object v11, v4

    move-object/from16 v33, v12

    move-object v12, v4

    const-wide/16 v16, 0x0

    move-wide/from16 v29, v13

    move-wide/from16 v13, v16

    move-object v15, v4

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v27, 0xc00

    const v28, 0xdffa

    move-object v4, v6

    move-object/from16 v34, v7

    move-wide/from16 v6, v29

    move-object/from16 v25, p7

    invoke-static/range {v4 .. v28}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    const/4 v4, 0x0

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    :goto_10
    const v5, -0x77abfcd0

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    move-object/from16 v7, v34

    if-eqz v7, :cond_20

    sget-object v5, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v0, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/content/Context;

    new-instance v6, LP1/h;

    invoke-direct {v6, v5}, LP1/h;-><init>(Landroid/content/Context;)V

    iput-object v7, v6, LP1/h;->c:Ljava/lang/Object;

    const/16 v5, 0x180

    invoke-virtual {v6, v5}, LP1/h;->b(I)V

    sget-object v5, LR1/b;->a:LR1/b;

    iput-object v5, v6, LP1/h;->i:LR1/b;

    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    const-string v8, "avatar:"

    invoke-static {v8, v5}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1d

    new-instance v9, LN1/b;

    invoke-direct {v9, v5}, LN1/b;-><init>(Ljava/lang/String;)V

    goto :goto_11

    :cond_1d
    move-object/from16 v9, v32

    :goto_11
    iput-object v9, v6, LP1/h;->e:LN1/b;

    invoke-virtual {v7}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    invoke-static {v8, v5}, LB/j;->y(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v6, LP1/h;->f:Ljava/lang/String;

    invoke-virtual {v6}, LP1/h;->a()LP1/i;

    move-result-object v5

    if-eqz v1, :cond_1e

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/UserProfile;->getDisplayName()Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_1f

    :cond_1e
    const-string v6, "listener"

    :cond_1f
    const-string v7, "Profile picture of "

    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    sget-object v7, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    move-object/from16 v8, v33

    invoke-static {v7, v8}, LG2/a;->n(LV/q;Lc0/P;)LV/q;

    move-result-object v7

    const/high16 v8, 0x180000

    invoke-static {v5, v6, v7, v0, v8}, LG1/t;->b(LP1/i;Ljava/lang/String;LV/q;LJ/p;I)V

    :cond_20
    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    const/4 v4, 0x1

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    move-object v4, v2

    move/from16 v5, v31

    :goto_12
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v10

    if-eqz v10, :cond_21

    new-instance v11, LV1/B3;

    move-object v0, v11

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move-wide/from16 v6, p5

    move/from16 v8, p8

    move/from16 v9, p9

    invoke-direct/range {v0 .. v9}, LV1/B3;-><init>(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJII)V

    iput-object v11, v10, LJ/s0;->d:LD2/e;

    :cond_21
    return-void
.end method

.method public static final k(LC/n;ZLO0/f;ZJLV/q;LJ/p;I)V
    .locals 17

    move-object/from16 v7, p0

    move/from16 v8, p1

    move-object/from16 v9, p2

    move/from16 v10, p3

    move-object/from16 v11, p6

    move-object/from16 v12, p7

    move/from16 v13, p8

    const/4 v0, 0x1

    const v1, -0x324ab118

    invoke-virtual {v12, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v13, 0x6

    const/4 v2, 0x4

    if-nez v1, :cond_2

    and-int/lit8 v1, v13, 0x8

    if-nez v1, :cond_0

    invoke-virtual {v12, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_0

    :cond_0
    invoke-virtual {v12, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    :goto_0
    if-eqz v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    :goto_1
    or-int/2addr v1, v13

    goto :goto_2

    :cond_2
    move v1, v13

    :goto_2
    and-int/lit8 v3, v13, 0x30

    if-nez v3, :cond_4

    invoke-virtual {v12, v8}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_3

    const/16 v3, 0x20

    goto :goto_3

    :cond_3
    const/16 v3, 0x10

    :goto_3
    or-int/2addr v1, v3

    :cond_4
    and-int/lit16 v3, v13, 0x180

    if-nez v3, :cond_6

    invoke-virtual {v12, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    const/16 v3, 0x100

    goto :goto_4

    :cond_5
    const/16 v3, 0x80

    :goto_4
    or-int/2addr v1, v3

    :cond_6
    and-int/lit16 v3, v13, 0xc00

    if-nez v3, :cond_8

    invoke-virtual {v12, v10}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_7

    const/16 v3, 0x800

    goto :goto_5

    :cond_7
    const/16 v3, 0x400

    :goto_5
    or-int/2addr v1, v3

    :cond_8
    and-int/lit16 v3, v13, 0x6000

    if-nez v3, :cond_9

    or-int/lit16 v1, v1, 0x2000

    :cond_9
    const/high16 v3, 0x30000

    and-int/2addr v3, v13

    if-nez v3, :cond_b

    invoke-virtual {v12, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/high16 v3, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v3, 0x10000

    :goto_6
    or-int/2addr v1, v3

    :cond_b
    const v3, 0x12493

    and-int/2addr v3, v1

    const v5, 0x12492

    if-ne v3, v5, :cond_d

    invoke-virtual/range {p7 .. p7}, LJ/p;->C()Z

    move-result v3

    if-nez v3, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    move-wide/from16 v5, p4

    goto/16 :goto_11

    :cond_d
    :goto_7
    invoke-virtual/range {p7 .. p7}, LJ/p;->S()V

    and-int/lit8 v3, v13, 0x1

    const v5, -0xe001

    if-eqz v3, :cond_f

    invoke-virtual/range {p7 .. p7}, LJ/p;->A()Z

    move-result v3

    if-eqz v3, :cond_e

    goto :goto_8

    :cond_e
    invoke-virtual/range {p7 .. p7}, LJ/p;->Q()V

    and-int/2addr v1, v5

    move-wide/from16 v14, p4

    goto :goto_9

    :cond_f
    :goto_8
    and-int/2addr v1, v5

    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    move-wide v14, v5

    :goto_9
    invoke-virtual/range {p7 .. p7}, LJ/p;->r()V

    sget-object v3, LO0/f;->e:LO0/f;

    sget-object v5, LO0/f;->d:LO0/f;

    const/4 v6, 0x0

    if-eqz v8, :cond_13

    sget v16, LC/E;->a:F

    if-ne v9, v5, :cond_10

    if-eqz v10, :cond_11

    :cond_10
    if-ne v9, v3, :cond_12

    if-eqz v10, :cond_12

    :cond_11
    move v3, v0

    goto :goto_a

    :cond_12
    move v3, v6

    :goto_a
    move v5, v3

    goto :goto_c

    :cond_13
    sget v16, LC/E;->a:F

    if-ne v9, v5, :cond_14

    if-eqz v10, :cond_15

    :cond_14
    if-ne v9, v3, :cond_16

    if-eqz v10, :cond_16

    :cond_15
    move v3, v0

    goto :goto_b

    :cond_16
    move v3, v6

    :goto_b
    if-nez v3, :cond_17

    move v5, v0

    goto :goto_c

    :cond_17
    move v5, v6

    :goto_c
    if-eqz v5, :cond_18

    sget-object v3, LV/a;->b:LV/f;

    goto :goto_d

    :cond_18
    sget-object v3, LV/a;->a:LV/f;

    :goto_d
    and-int/lit8 v4, v1, 0xe

    if-eq v4, v2, :cond_1a

    and-int/lit8 v2, v1, 0x8

    if-eqz v2, :cond_19

    invoke-virtual {v12, v7}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_19

    goto :goto_e

    :cond_19
    move v2, v6

    goto :goto_f

    :cond_1a
    :goto_e
    move v2, v0

    :goto_f
    and-int/lit8 v1, v1, 0x70

    const/16 v0, 0x20

    if-ne v1, v0, :cond_1b

    const/4 v0, 0x1

    goto :goto_10

    :cond_1b
    move v0, v6

    :goto_10
    or-int/2addr v0, v2

    invoke-virtual {v12, v5}, LJ/p;->h(Z)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1c

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_1d

    :cond_1c
    new-instance v1, LC/f;

    invoke-direct {v1, v7, v8, v5}, LC/f;-><init>(LC/n;ZZ)V

    invoke-virtual {v12, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1d
    check-cast v1, LD2/c;

    invoke-static {v11, v1}, LB0/j;->a(LV/q;LD2/c;)LV/q;

    move-result-object v6

    sget-object v0, Lv0/f0;->q:LJ/Y0;

    invoke-virtual {v12, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lv0/N0;

    new-instance v2, LC/d;

    move-object v0, v2

    move-object v9, v2

    move-object v8, v3

    move-wide v2, v14

    move v10, v4

    move v4, v5

    move-object v5, v6

    move-object/from16 v6, p0

    invoke-direct/range {v0 .. v6}, LC/d;-><init>(Lv0/N0;JZLV/q;LC/n;)V

    const v0, 0x10b320d1

    invoke-static {v0, v9, v12}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v0

    or-int/lit16 v1, v10, 0x180

    invoke-static {v7, v8, v0, v12, v1}, Lp3/d;->e(LC/n;LV/d;LR/a;LJ/p;I)V

    move-wide v5, v14

    :goto_11
    invoke-virtual/range {p7 .. p7}, LJ/p;->u()LJ/s0;

    move-result-object v9

    if-eqz v9, :cond_1e

    new-instance v10, LC/e;

    move-object v0, v10

    move-object/from16 v1, p0

    move/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v7, p6

    move/from16 v8, p8

    invoke-direct/range {v0 .. v8}, LC/e;-><init>(LC/n;ZLO0/f;ZJLV/q;I)V

    iput-object v10, v9, LJ/s0;->d:LD2/e;

    :cond_1e
    return-void
.end method

.method public static final l(LV/q;LD2/a;ZLJ/p;I)V
    .locals 2

    const v0, 0x7ddd909a

    invoke-virtual {p3, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LJ/p;->h(Z)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v0, v0, 0x93

    const/16 v1, 0x92

    if-ne v0, v1, :cond_7

    invoke-virtual {p3}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p3}, LJ/p;->Q()V

    goto :goto_5

    :cond_7
    :goto_4
    sget v0, LC/E;->a:F

    sget v1, LC/E;->b:F

    invoke-static {p0, v0, v1}, Landroidx/compose/foundation/layout/a;->u(LV/q;FF)LV/q;

    move-result-object v0

    new-instance v1, LC/j;

    invoke-direct {v1, p1, p2}, LC/j;-><init>(LD2/a;Z)V

    invoke-static {v0, v1}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    invoke-static {p3, v0}, Lt/b;->b(LJ/p;LV/q;)V

    :goto_5
    invoke-virtual {p3}, LJ/p;->u()LJ/s0;

    move-result-object p3

    if-eqz p3, :cond_8

    new-instance v0, LC/g;

    invoke-direct {v0, p0, p1, p2, p4}, LC/g;-><init>(LV/q;LD2/a;ZI)V

    iput-object v0, p3, LJ/s0;->d:LD2/e;

    :cond_8
    return-void
.end method

.method public static final m(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final n(ZLO0/f;LC/X;LJ/p;I)V
    .locals 14

    move v9, p0

    move-object v10, p1

    move-object/from16 v11, p2

    move-object/from16 v12, p3

    move/from16 v13, p4

    const v0, -0x50245748

    invoke-virtual {v12, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v13, 0x6

    const/4 v1, 0x4

    if-nez v0, :cond_1

    invoke-virtual {v12, p0}, LJ/p;->h(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v13

    goto :goto_1

    :cond_1
    move v0, v13

    :goto_1
    and-int/lit8 v2, v13, 0x30

    if-nez v2, :cond_3

    invoke-virtual {v12, p1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    and-int/lit16 v2, v13, 0x180

    if-nez v2, :cond_5

    invoke-virtual {v12, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v0, 0x93

    const/16 v3, 0x92

    if-ne v2, v3, :cond_7

    invoke-virtual/range {p3 .. p3}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->Q()V

    goto/16 :goto_6

    :cond_7
    :goto_4
    and-int/lit8 v2, v0, 0xe

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v2, v1, :cond_8

    move v5, v4

    goto :goto_5

    :cond_8
    move v5, v3

    :goto_5
    invoke-virtual {v12, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v7, LJ/l;->a:LJ/W;

    if-nez v5, :cond_9

    if-ne v6, v7, :cond_a

    :cond_9
    new-instance v6, LC/V;

    invoke-direct {v6, v11, p0}, LC/V;-><init>(LC/X;Z)V

    invoke-virtual {v12, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_a
    check-cast v6, Ly/m0;

    invoke-virtual {v12, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v5

    if-ne v2, v1, :cond_b

    move v3, v4

    :cond_b
    or-int v1, v5, v3

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_c

    if-ne v2, v7, :cond_d

    :cond_c
    new-instance v2, LC/Y;

    invoke-direct {v2, v11, p0}, LC/Y;-><init>(LC/X;Z)V

    invoke-virtual {v12, v2}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object v1, v2

    check-cast v1, LC/n;

    invoke-virtual/range {p2 .. p2}, LC/X;->j()LJ0/w;

    move-result-object v2

    iget-wide v2, v2, LJ0/w;->b:J

    invoke-static {v2, v3}, LD0/I;->f(J)Z

    move-result v3

    sget-object v2, LV/n;->a:LV/n;

    invoke-virtual {v12, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual/range {p3 .. p3}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_e

    if-ne v5, v7, :cond_f

    :cond_e
    new-instance v5, LC/Z;

    const/4 v4, 0x0

    invoke-direct {v5, v6, v4}, LC/Z;-><init>(Ly/m0;Lu2/d;)V

    invoke-virtual {v12, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    check-cast v5, LD2/e;

    invoke-static {v2, v6, v5}, Lo0/w;->a(LV/q;Ljava/lang/Object;LD2/e;)LV/q;

    move-result-object v6

    shl-int/lit8 v0, v0, 0x3

    and-int/lit16 v8, v0, 0x3f0

    const-wide/16 v4, 0x0

    move-object v0, v1

    move v1, p0

    move-object v2, p1

    move-object/from16 v7, p3

    invoke-static/range {v0 .. v8}, Lp3/d;->k(LC/n;ZLO0/f;ZJLV/q;LJ/p;I)V

    :goto_6
    invoke-virtual/range {p3 .. p3}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance v1, LC/g;

    invoke-direct {v1, p0, p1, v11, v13}, LC/g;-><init>(ZLO0/f;LC/X;I)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_10
    return-void
.end method

.method public static final o(Lcom/ar/music/app/data/Track;Ljava/util/ArrayList;LV1/j4;LV1/S2;LV/q;Ljava/lang/Integer;Ljava/lang/String;ZFLJ/p;I)V
    .locals 25

    move-object/from16 v10, p0

    move-object/from16 v11, p2

    move-object/from16 v12, p3

    move/from16 v13, p8

    move-object/from16 v14, p9

    move/from16 v15, p10

    const-string v0, "track"

    invoke-static {v0, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "state"

    invoke-static {v0, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x3fb2c6f2

    invoke-virtual {v14, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v15, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, v15, 0x8

    if-nez v0, :cond_0

    invoke-virtual {v14, v10}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {v14, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, v15

    goto :goto_2

    :cond_2
    move v0, v15

    :goto_2
    and-int/lit8 v2, v15, 0x30

    move-object/from16 v9, p1

    if-nez v2, :cond_4

    invoke-virtual {v14, v9}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x20

    goto :goto_3

    :cond_3
    const/16 v2, 0x10

    :goto_3
    or-int/2addr v0, v2

    :cond_4
    and-int/lit16 v2, v15, 0x180

    if-nez v2, :cond_7

    and-int/lit16 v2, v15, 0x200

    if-nez v2, :cond_5

    invoke-virtual {v14, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_4

    :cond_5
    invoke-virtual {v14, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_4
    if-eqz v2, :cond_6

    const/16 v2, 0x100

    goto :goto_5

    :cond_6
    const/16 v2, 0x80

    :goto_5
    or-int/2addr v0, v2

    :cond_7
    and-int/lit16 v2, v15, 0xc00

    if-nez v2, :cond_a

    and-int/lit16 v2, v15, 0x1000

    if-nez v2, :cond_8

    invoke-virtual {v14, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_6

    :cond_8
    invoke-virtual {v14, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    :goto_6
    if-eqz v2, :cond_9

    const/16 v2, 0x800

    goto :goto_7

    :cond_9
    const/16 v2, 0x400

    :goto_7
    or-int/2addr v0, v2

    :cond_a
    or-int/lit16 v0, v0, 0x6000

    const/high16 v2, 0x30000

    and-int/2addr v2, v15

    move-object/from16 v8, p5

    if-nez v2, :cond_c

    invoke-virtual {v14, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    const/high16 v2, 0x20000

    goto :goto_8

    :cond_b
    const/high16 v2, 0x10000

    :goto_8
    or-int/2addr v0, v2

    :cond_c
    const/high16 v2, 0x180000

    and-int/2addr v2, v15

    move-object/from16 v7, p6

    if-nez v2, :cond_e

    invoke-virtual {v14, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    const/high16 v2, 0x100000

    goto :goto_9

    :cond_d
    const/high16 v2, 0x80000

    :goto_9
    or-int/2addr v0, v2

    :cond_e
    const/high16 v2, 0xc00000

    and-int/2addr v2, v15

    move/from16 v6, p7

    if-nez v2, :cond_10

    invoke-virtual {v14, v6}, LJ/p;->h(Z)Z

    move-result v2

    if-eqz v2, :cond_f

    const/high16 v2, 0x800000

    goto :goto_a

    :cond_f
    const/high16 v2, 0x400000

    :goto_a
    or-int/2addr v0, v2

    :cond_10
    const/high16 v2, 0x6000000

    and-int/2addr v2, v15

    if-nez v2, :cond_12

    invoke-virtual {v14, v13}, LJ/p;->d(F)Z

    move-result v2

    if-eqz v2, :cond_11

    const/high16 v2, 0x4000000

    goto :goto_b

    :cond_11
    const/high16 v2, 0x2000000

    :goto_b
    or-int/2addr v0, v2

    :cond_12
    const v2, 0x2492493

    and-int/2addr v2, v0

    const v4, 0x2492492

    if-ne v2, v4, :cond_14

    invoke-virtual/range {p9 .. p9}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_13

    goto :goto_c

    :cond_13
    invoke-virtual/range {p9 .. p9}, LJ/p;->Q()V

    move-object/from16 v5, p4

    goto/16 :goto_12

    :cond_14
    :goto_c
    sget-object v5, LV/n;->a:LV/n;

    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v14, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LW1/a;

    sget-object v2, LW1/c;->d:LJ/Y0;

    invoke-virtual {v14, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/b;

    invoke-virtual/range {p0 .. p0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    iget-object v3, v11, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_15

    iget-boolean v1, v11, LV1/j4;->F:Z

    if-eqz v1, :cond_15

    const/16 v18, 0x1

    goto :goto_d

    :cond_15
    const/16 v18, 0x0

    :goto_d
    invoke-static {v5, v13}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v19

    const v1, 0x7bb82f90

    invoke-virtual {v14, v1}, LJ/p;->V(I)V

    and-int/lit16 v1, v0, 0x1c00

    const/16 v3, 0x800

    if-eq v1, v3, :cond_17

    and-int/lit16 v1, v0, 0x1000

    if-eqz v1, :cond_16

    invoke-virtual {v14, v12}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    goto :goto_e

    :cond_16
    const/4 v1, 0x0

    goto :goto_f

    :cond_17
    :goto_e
    const/4 v1, 0x1

    :goto_f
    and-int/lit8 v3, v0, 0xe

    move-object/from16 v17, v5

    const/4 v5, 0x4

    if-eq v3, v5, :cond_19

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_18

    invoke-virtual {v14, v10}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_18

    goto :goto_10

    :cond_18
    const/4 v3, 0x0

    goto :goto_11

    :cond_19
    :goto_10
    const/4 v3, 0x1

    :goto_11
    or-int v0, v1, v3

    invoke-virtual/range {p9 .. p9}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_1a

    sget-object v0, LJ/l;->a:LJ/W;

    if-ne v1, v0, :cond_1b

    :cond_1a
    new-instance v1, LV1/P;

    const/4 v0, 0x0

    invoke-direct {v1, v12, v10, v0}, LV1/P;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;I)V

    invoke-virtual {v14, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1b
    move-object/from16 v23, v1

    check-cast v23, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v14, v0}, LJ/p;->q(Z)V

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x7

    invoke-static/range {v19 .. v24}, Landroidx/compose/foundation/a;->f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;

    move-result-object v16

    const/16 v0, 0x1a

    int-to-float v5, v0

    const/16 v0, 0xa

    int-to-float v0, v0

    new-instance v3, Lt/Z;

    invoke-direct {v3, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/4 v0, 0x7

    int-to-float v1, v0

    new-instance v0, LV1/a0;

    move-object/from16 p4, v0

    move/from16 v19, v1

    move-object/from16 v1, p0

    move-object/from16 v20, v3

    move-object v3, v4

    move-object/from16 v4, p5

    move/from16 v21, v5

    move-object/from16 v5, p6

    move/from16 v6, v18

    move/from16 v7, p7

    move-object/from16 v8, p3

    move-object/from16 v9, p1

    invoke-direct/range {v0 .. v9}, LV1/a0;-><init>(Lcom/ar/music/app/data/Track;LW1/b;LW1/a;Ljava/lang/Integer;Ljava/lang/String;ZZLV1/S2;Ljava/util/ArrayList;)V

    const v0, -0x3f21c5bf

    move-object/from16 v1, p4

    invoke-static {v0, v1, v14}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v8, 0x10

    const/4 v4, 0x0

    const v7, 0x30db0

    move-object/from16 v0, v16

    move/from16 v1, v21

    move-object/from16 v2, v20

    move/from16 v3, v19

    move-object/from16 v6, p9

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    move-object/from16 v5, v17

    :goto_12
    invoke-virtual/range {p9 .. p9}, LJ/p;->u()LJ/s0;

    move-result-object v14

    if-eqz v14, :cond_1c

    new-instance v9, LV1/Q;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-object v11, v9

    move/from16 v9, p8

    move/from16 v10, p10

    invoke-direct/range {v0 .. v10}, LV1/Q;-><init>(Lcom/ar/music/app/data/Track;Ljava/util/ArrayList;LV1/j4;LV1/S2;LV/q;Ljava/lang/Integer;Ljava/lang/String;ZFI)V

    iput-object v11, v14, LJ/s0;->d:LD2/e;

    :cond_1c
    return-void
.end method

.method public static final p(LY/e;J)Z
    .locals 6

    move-object v0, p0

    check-cast v0, LV/p;

    iget-object v0, v0, LV/p;->d:LV/p;

    iget-boolean v0, v0, LV/p;->p:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object p0

    iget-object p0, p0, Lu0/D;->y:LJ/t;

    iget-object p0, p0, LJ/t;->c:Ljava/lang/Object;

    check-cast p0, Lu0/t;

    iget-object v0, p0, Lu0/t;->M:Lu0/n0;

    iget-boolean v0, v0, LV/p;->p:Z

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget-wide v2, p0, Ls0/Q;->f:J

    const/16 v0, 0x20

    shr-long v4, v2, v0

    long-to-int v0, v4

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    long-to-int v2, v2

    const-wide/16 v3, 0x0

    invoke-virtual {p0, v3, v4}, Lu0/Z;->a0(J)J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/c;->d(J)F

    move-result p0

    invoke-static {v3, v4}, Lb0/c;->e(J)F

    move-result v3

    int-to-float v0, v0

    add-float/2addr v0, p0

    int-to-float v2, v2

    add-float/2addr v2, v3

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result v4

    cmpg-float p0, p0, v4

    if-gtz p0, :cond_2

    cmpg-float p0, v4, v0

    if-gtz p0, :cond_2

    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p0

    cmpg-float p1, v3, p0

    if-gtz p1, :cond_2

    cmpg-float p0, p0, v2

    if-gtz p0, :cond_2

    const/4 v1, 0x1

    :cond_2
    :goto_0
    return v1
.end method

.method public static q(I)V
    .locals 5

    const/4 v0, 0x2

    if-gt v0, p0, :cond_0

    const/16 v1, 0x25

    if-ge p0, v1, :cond_0

    return-void

    :cond_0
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "radix "

    const-string v3, " was not in valid range "

    invoke-static {v2, v3, p0}, LB/j;->p(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/StringBuilder;

    move-result-object p0

    new-instance v2, LK2/d;

    const/4 v3, 0x1

    const/16 v4, 0x24

    invoke-direct {v2, v0, v4, v3}, LK2/b;-><init>(III)V

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public static final r(IIIILQ1/f;)D
    .locals 4

    int-to-double v0, p2

    int-to-double v2, p0

    div-double/2addr v0, v2

    int-to-double p2, p3

    int-to-double p0, p1

    div-double/2addr p2, p0

    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_1

    const/4 p1, 0x1

    if-ne p0, p1, :cond_0

    invoke-static {v0, v1, p2, p3}, Ljava/lang/Math;->min(DD)D

    move-result-wide p0

    goto :goto_0

    :cond_0
    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_1
    invoke-static {v0, v1, p2, p3}, Ljava/lang/Math;->max(DD)D

    move-result-wide p0

    :goto_0
    return-wide p0
.end method

.method public static final s(Lb0/d;FF)Z
    .locals 2

    iget v0, p0, Lb0/d;->a:F

    iget v1, p0, Lb0/d;->c:F

    cmpg-float v1, p1, v1

    if-gtz v1, :cond_0

    cmpg-float p1, v0, p1

    if-gtz p1, :cond_0

    iget p1, p0, Lb0/d;->d:F

    cmpg-float p1, p2, p1

    if-gtz p1, :cond_0

    iget p0, p0, Lb0/d;->b:F

    cmpg-float p0, p0, p2

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static t(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;LQ1/g;LQ1/f;Z)Landroid/graphics/Bitmap;
    .locals 5

    instance-of v0, p0, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v0, :cond_5

    move-object v0, p0

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v1

    if-eqz p1, :cond_1

    sget-object v2, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-ne p1, v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, p1

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :goto_1
    if-ne v1, v2, :cond_5

    if-eqz p4, :cond_2

    goto :goto_4

    :cond_2
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p4

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    sget-object v2, LQ1/g;->c:LQ1/g;

    invoke-static {p2, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    goto :goto_2

    :cond_3
    iget-object v3, p2, LQ1/g;->a:Landroid/support/v4/media/session/b;

    invoke-static {v3, p3}, LS1/e;->d(Landroid/support/v4/media/session/b;LQ1/f;)I

    move-result v3

    :goto_2
    invoke-static {p2, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    goto :goto_3

    :cond_4
    iget-object v2, p2, LQ1/g;->b:Landroid/support/v4/media/session/b;

    invoke-static {v2, p3}, LS1/e;->d(Landroid/support/v4/media/session/b;LQ1/f;)I

    move-result v2

    :goto_3
    invoke-static {p4, v1, v3, v2, p3}, Lp3/d;->r(IIIILQ1/f;)D

    move-result-wide v1

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    cmpg-double p4, v1, v3

    if-nez p4, :cond_5

    :goto_4
    return-object v0

    :cond_5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    sget-object p4, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    instance-of p4, p0, Landroid/graphics/drawable/BitmapDrawable;

    const/4 v0, 0x0

    if-eqz p4, :cond_6

    move-object v1, p0

    check-cast v1, Landroid/graphics/drawable/BitmapDrawable;

    goto :goto_5

    :cond_6
    move-object v1, v0

    :goto_5
    if-eqz v1, :cond_7

    invoke-virtual {v1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    goto :goto_6

    :cond_7
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v1

    :goto_6
    const/16 v2, 0x200

    if-lez v1, :cond_8

    goto :goto_7

    :cond_8
    move v1, v2

    :goto_7
    if-eqz p4, :cond_9

    move-object v0, p0

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    :cond_9
    if-eqz v0, :cond_a

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object p4

    if-eqz p4, :cond_a

    invoke-virtual {p4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p4

    goto :goto_8

    :cond_a
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result p4

    :goto_8
    if-lez p4, :cond_b

    move v2, p4

    :cond_b
    sget-object p4, LQ1/g;->c:LQ1/g;

    invoke-static {p2, p4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    move v0, v1

    goto :goto_9

    :cond_c
    iget-object v0, p2, LQ1/g;->a:Landroid/support/v4/media/session/b;

    invoke-static {v0, p3}, LS1/e;->d(Landroid/support/v4/media/session/b;LQ1/f;)I

    move-result v0

    :goto_9
    invoke-static {p2, p4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_d

    move p2, v2

    goto :goto_a

    :cond_d
    iget-object p2, p2, LQ1/g;->b:Landroid/support/v4/media/session/b;

    invoke-static {p2, p3}, LS1/e;->d(Landroid/support/v4/media/session/b;LQ1/f;)I

    move-result p2

    :goto_a
    invoke-static {v1, v2, v0, p2, p3}, Lp3/d;->r(IIIILQ1/f;)D

    move-result-wide p2

    int-to-double v0, v1

    mul-double/2addr v0, p2

    invoke-static {v0, v1}, LG2/a;->G(D)I

    move-result p4

    int-to-double v0, v2

    mul-double/2addr p2, v0

    invoke-static {p2, p3}, LG2/a;->G(D)I

    move-result p2

    if-eqz p1, :cond_e

    sget-object p3, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-ne p1, p3, :cond_f

    :cond_e
    sget-object p1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :cond_f
    invoke-static {p4, p2, p1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object p3

    iget v0, p3, Landroid/graphics/Rect;->left:I

    iget v1, p3, Landroid/graphics/Rect;->top:I

    iget v2, p3, Landroid/graphics/Rect;->right:I

    iget p3, p3, Landroid/graphics/Rect;->bottom:I

    const/4 v3, 0x0

    invoke-virtual {p0, v3, v3, p4, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    new-instance p2, Landroid/graphics/Canvas;

    invoke-direct {p2, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {p0, p2}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0, v0, v1, v2, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    return-object p1
.end method

.method public static final u(LZ/d;F)Lc0/g;
    .locals 23

    move-object/from16 v0, p0

    move/from16 v3, p1

    float-to-double v1, v3

    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v1

    double-to-float v1, v1

    float-to-int v1, v1

    mul-int/lit8 v1, v1, 0x2

    sget-object v2, Lp3/l;->a:Lc0/g;

    sget-object v4, Lp3/l;->b:Lc0/c;

    sget-object v5, Lp3/l;->c:Le0/b;

    if-eqz v2, :cond_1

    if-eqz v4, :cond_1

    iget-object v6, v2, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    if-gt v1, v7, :cond_1

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    if-le v1, v6, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    move-object v9, v2

    move-object v10, v4

    goto :goto_2

    :cond_1
    :goto_1
    const/4 v2, 0x1

    invoke-static {v1, v1, v2}, Lc0/p;->f(III)Lc0/g;

    move-result-object v2

    sput-object v2, Lp3/l;->a:Lc0/g;

    invoke-static {v2}, Lc0/p;->a(Lc0/g;)Lc0/c;

    move-result-object v4

    sput-object v4, Lp3/l;->b:Lc0/c;

    goto :goto_0

    :goto_2
    if-nez v5, :cond_2

    new-instance v1, Le0/b;

    invoke-direct {v1}, Le0/b;-><init>()V

    sput-object v1, Lp3/l;->c:Le0/b;

    goto :goto_3

    :cond_2
    move-object v1, v5

    :goto_3
    iget-object v2, v0, LZ/d;->d:LZ/b;

    invoke-interface {v2}, LZ/b;->getLayoutDirection()LP0/k;

    move-result-object v2

    iget-object v4, v9, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    int-to-float v4, v4

    invoke-static {v5, v4}, Lp3/d;->m(FF)J

    move-result-wide v4

    iget-object v8, v1, Le0/b;->d:Le0/a;

    iget-object v7, v8, Le0/a;->a:LP0/b;

    iget-object v6, v8, Le0/a;->b:LP0/k;

    iget-object v14, v8, Le0/a;->c:Lc0/r;

    iget-wide v12, v8, Le0/a;->d:J

    iput-object v0, v8, Le0/a;->a:LP0/b;

    iput-object v2, v8, Le0/a;->b:LP0/k;

    iput-object v10, v8, Le0/a;->c:Lc0/r;

    iput-wide v4, v8, Le0/a;->d:J

    invoke-virtual {v10}, Lc0/c;->n()V

    sget-wide v4, Lc0/u;->b:J

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v16

    const/16 v18, 0x3a

    const-wide/16 v19, 0x0

    move-object v11, v1

    move-wide/from16 v21, v12

    move-wide v12, v4

    move-object v4, v14

    move-wide/from16 v14, v19

    invoke-static/range {v11 .. v18}, Le0/d;->N(Le0/d;JJJI)V

    const-wide v19, 0xff000000L

    invoke-static/range {v19 .. v20}, Lc0/p;->d(J)J

    move-result-wide v12

    invoke-static {v3, v3}, Lp3/d;->m(FF)J

    move-result-wide v16

    const/16 v18, 0x78

    const-wide/16 v14, 0x0

    invoke-static/range {v11 .. v18}, Le0/d;->N(Le0/d;JJJI)V

    invoke-static/range {v19 .. v20}, Lc0/p;->d(J)J

    move-result-wide v11

    invoke-static {v3, v3}, La/a;->P(FF)J

    move-result-wide v13

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x78

    move-object v0, v1

    move-wide v1, v11

    move/from16 v3, p1

    move-object v11, v4

    move-wide v4, v13

    move-object v12, v6

    move v6, v15

    move-object v13, v7

    move-object/from16 v7, v16

    move-object v14, v8

    move/from16 v8, v17

    invoke-static/range {v0 .. v8}, Le0/d;->J(Le0/d;JFJFLe0/g;I)V

    invoke-virtual {v10}, Lc0/c;->l()V

    iput-object v13, v14, Le0/a;->a:LP0/b;

    iput-object v12, v14, Le0/a;->b:LP0/k;

    iput-object v11, v14, Le0/a;->c:Lc0/r;

    move-wide/from16 v0, v21

    iput-wide v0, v14, Le0/a;->d:J

    return-object v9
.end method

.method public static final v(CCZ)Z
    .locals 2

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-nez p2, :cond_1

    return v1

    :cond_1
    invoke-static {p0}, Ljava/lang/Character;->toUpperCase(C)C

    move-result p0

    invoke-static {p1}, Ljava/lang/Character;->toUpperCase(C)C

    move-result p1

    if-eq p0, p1, :cond_3

    invoke-static {p0}, Ljava/lang/Character;->toLowerCase(C)C

    move-result p0

    invoke-static {p1}, Ljava/lang/Character;->toLowerCase(C)C

    move-result p1

    if-ne p0, p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v1

    :cond_3
    :goto_0
    return v0
.end method

.method public static final w(II)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final x(F)F
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    const-wide v2, 0x1ffffffffL

    and-long/2addr v0, v2

    const/4 v2, 0x3

    int-to-long v2, v2

    div-long/2addr v0, v2

    long-to-int v0, v0

    const v1, 0x2a510554

    add-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    mul-float v1, v0, v0

    div-float v1, p0, v1

    sub-float v1, v0, v1

    const v2, 0x3eaaaaab

    mul-float/2addr v1, v2

    sub-float/2addr v0, v1

    mul-float v1, v0, v0

    div-float/2addr p0, v1

    sub-float p0, v0, p0

    mul-float/2addr p0, v2

    sub-float/2addr v0, p0

    return v0
.end method

.method public static y(LB/b;LP0/k;LD0/J;LP0/b;LI0/k;)LB/b;
    .locals 2

    if-eqz p0, :cond_0

    iget-object v0, p0, LB/b;->a:LP0/k;

    if-ne p1, v0, :cond_0

    iget-object v0, p0, LB/b;->b:LD0/J;

    invoke-static {p2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p3}, LP0/b;->a()F

    move-result v0

    iget-object v1, p0, LB/b;->c:LP0/c;

    iget v1, v1, LP0/c;->d:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_0

    iget-object v0, p0, LB/b;->d:LI0/k;

    if-ne p4, v0, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LB/b;->h:LB/b;

    if-eqz p0, :cond_1

    iget-object v0, p0, LB/b;->a:LP0/k;

    if-ne p1, v0, :cond_1

    iget-object v0, p0, LB/b;->b:LD0/J;

    invoke-static {p2, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p3}, LP0/b;->a()F

    move-result v0

    iget-object v1, p0, LB/b;->c:LP0/c;

    iget v1, v1, LP0/c;->d:F

    cmpg-float v0, v0, v1

    if-nez v0, :cond_1

    iget-object v0, p0, LB/b;->d:LI0/k;

    if-ne p4, v0, :cond_1

    return-object p0

    :cond_1
    new-instance p0, LB/b;

    invoke-static {p2, p1}, Lp3/d;->O(LD0/J;LP0/k;)LD0/J;

    move-result-object p2

    invoke-interface {p3}, LP0/b;->a()F

    move-result v0

    invoke-interface {p3}, LP0/b;->p()F

    move-result p3

    new-instance v1, LP0/c;

    invoke-direct {v1, v0, p3}, LP0/c;-><init>(FF)V

    invoke-direct {p0, p1, p2, v1, p4}, LB/b;-><init>(LP0/k;LD0/J;LP0/c;LI0/k;)V

    sput-object p0, LB/b;->h:LB/b;

    return-object p0
.end method

.method public static final z(J)J
    .locals 4

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v0, p0, v0

    if-eqz v0, :cond_0

    const/16 v0, 0x20

    shr-long v0, p0, v0

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    div-float/2addr p0, v1

    invoke-static {v0, p0}, La/a;->P(FF)J

    move-result-wide p0

    return-wide p0

    :cond_0
    invoke-static {}, LG2/a;->L()V

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public hashCode()I
    .locals 1

    iget v0, p0, Lp3/d;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0

    :pswitch_0
    invoke-virtual {p0}, Lp3/d;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lp3/d;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v0

    invoke-virtual {v0}, LE2/f;->b()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_0
    .end packed-switch
.end method
