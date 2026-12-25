.class public final synthetic LV1/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:LV/q;

.field public final synthetic f:J

.field public final synthetic g:I

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(ZLV/q;JIFFII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/e0;->d:Z

    iput-object p2, p0, LV1/e0;->e:LV/q;

    iput-wide p3, p0, LV1/e0;->f:J

    iput p5, p0, LV1/e0;->g:I

    iput p6, p0, LV1/e0;->h:F

    iput p7, p0, LV1/e0;->i:F

    iput p8, p0, LV1/e0;->j:I

    iput p9, p0, LV1/e0;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LV1/e0;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget v6, p0, LV1/e0;->i:F

    iget v9, p0, LV1/e0;->k:I

    iget-boolean v0, p0, LV1/e0;->d:Z

    iget-object v1, p0, LV1/e0;->e:LV/q;

    iget-wide v2, p0, LV1/e0;->f:J

    iget v4, p0, LV1/e0;->g:I

    iget v5, p0, LV1/e0;->h:F

    invoke-static/range {v0 .. v9}, LV1/C0;->g(ZLV/q;JIFFLJ/p;II)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
