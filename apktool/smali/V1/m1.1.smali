.class public final synthetic LV1/m1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(ZII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/m1;->d:Z

    iput p2, p0, LV1/m1;->e:I

    iput p3, p0, LV1/m1;->f:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p2, p0, LV1/m1;->f:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-boolean v0, p0, LV1/m1;->d:Z

    iget v1, p0, LV1/m1;->e:I

    invoke-static {v1, p2, p1, v0}, LG2/a;->d(IILJ/p;Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
