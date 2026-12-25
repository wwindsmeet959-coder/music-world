.class public abstract Lk2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lo2/c;"
    }
.end annotation


# direct methods
.method public static a(Ljava/util/Map;Lj2/d;)Lk2/a$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lj2/d;",
            ")",
            "Lk2/a$b;"
        }
    .end annotation

    new-instance v0, Lk2/a$b;

    invoke-direct {v0, p0, p1}, Lk2/a$b;-><init>(Ljava/util/Map;Lj2/d;)V

    return-object v0
.end method
