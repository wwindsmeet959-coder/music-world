.class public final synthetic LV1/B3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/UserProfile;

.field public final synthetic e:LV1/S2;

.field public final synthetic f:F

.field public final synthetic g:LV/q;

.field public final synthetic h:Z

.field public final synthetic i:J

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/B3;->d:Lcom/ar/music/app/data/UserProfile;

    iput-object p2, p0, LV1/B3;->e:LV1/S2;

    iput p3, p0, LV1/B3;->f:F

    iput-object p4, p0, LV1/B3;->g:LV/q;

    iput-boolean p5, p0, LV1/B3;->h:Z

    iput-wide p6, p0, LV1/B3;->i:J

    iput p8, p0, LV1/B3;->j:I

    iput p9, p0, LV1/B3;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/B3;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-wide v5, p0, LV1/B3;->i:J

    iget v9, p0, LV1/B3;->k:I

    iget-object v0, p0, LV1/B3;->d:Lcom/ar/music/app/data/UserProfile;

    iget-object v1, p0, LV1/B3;->e:LV1/S2;

    iget v2, p0, LV1/B3;->f:F

    iget-object v3, p0, LV1/B3;->g:LV/q;

    iget-boolean v4, p0, LV1/B3;->h:Z

    invoke-static/range {v0 .. v9}, Lp3/d;->j(Lcom/ar/music/app/data/UserProfile;LV1/S2;FLV/q;ZJLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
