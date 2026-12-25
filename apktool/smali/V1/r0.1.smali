.class public final synthetic LV1/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:LV/q;

.field public final synthetic e:J

.field public final synthetic f:I

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(LV/q;JIFFI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/r0;->d:LV/q;

    iput-wide p2, p0, LV1/r0;->e:J

    iput p4, p0, LV1/r0;->f:I

    iput p5, p0, LV1/r0;->g:F

    iput p6, p0, LV1/r0;->h:F

    iput p7, p0, LV1/r0;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    iget p1, p0, LV1/r0;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v7

    iget-object v0, p0, LV1/r0;->d:LV/q;

    iget-wide v1, p0, LV1/r0;->e:J

    iget v3, p0, LV1/r0;->f:I

    iget v4, p0, LV1/r0;->g:F

    iget v5, p0, LV1/r0;->h:F

    invoke-static/range {v0 .. v7}, LV1/C0;->b(LV/q;JIFFLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
