.class public final synthetic LV1/e4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:LV1/S2;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LV1/S2;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/e4;->d:LV1/S2;

    iput p2, p0, LV1/e4;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, LV1/e4;->d:LV1/S2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LV1/c2;

    iget v2, p0, LV1/e4;->e:I

    invoke-direct {v1, v2, p1}, LV1/c2;-><init>(IF)V

    invoke-virtual {v0, v1}, LV1/S2;->n0(LD2/c;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
