.class public abstract LN2/n;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LN2/l;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LN2/l;

    const-string v1, "[\\x00-\\x20]*[+-]?(NaN|Infinity|((((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)([eE][+-]?(\\p{Digit}+))?)|(\\.((\\p{Digit}+))([eE][+-]?(\\p{Digit}+))?)|(((0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+)))[pP][+-]?(\\p{Digit}+)))[fFdD]?))[\\x00-\\x20]*"

    invoke-direct {v0, v1}, LN2/l;-><init>(Ljava/lang/String;)V

    sput-object v0, LN2/n;->a:LN2/l;

    return-void
.end method
